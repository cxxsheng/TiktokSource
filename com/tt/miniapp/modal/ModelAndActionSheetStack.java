package com.tt.miniapp.modal;

import android.app.Application;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.frontendapiinterface.OnStartPageListener;
import com.tt.frontendapiinterface.PriorityDispatchBackPressedHandler;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.view.lift.LiftLayout;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ModelAndActionSheetStack {
    public static final Companion Companion = new Companion();
    public static final ConcurrentHashMap<String, ModelAndActionSheetStack> stackMap = new ConcurrentHashMap<>();
    public boolean inited;
    public final LinkedList<DialogV2> stack = new LinkedList<>();

    public final boolean clickModalDialogCancelButton() {
        ModalDialogV2 modalDialogV2FindTopModalDialog = findTopModalDialog();
        if (modalDialogV2FindTopModalDialog != null) {
            modalDialogV2FindTopModalDialog.setCancel();
            return true;
        }
        return false;
    }

    public final boolean clickModalDialogConfirmButton() {
        ModalDialogV2 modalDialogV2FindTopModalDialog = findTopModalDialog();
        if (modalDialogV2FindTopModalDialog != null) {
            modalDialogV2FindTopModalDialog.setConfirm();
            return true;
        }
        return false;
    }

    private final ModalDialogV2 findTopModalDialog() {
        for (int size = this.stack.size() - 1; -1 < size; size--) {
            DialogV2 dialogV2 = this.stack.get(size);
            Intrinsics.checkNotNullExpressionValue(dialogV2, "stack[i]");
            DialogV2 dialogV22 = dialogV2;
            if (dialogV22 instanceof ModalDialogV2) {
                return (ModalDialogV2) dialogV22;
            }
        }
        return null;
    }

    public final void offer(DialogV2 model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.stack.offer(model);
    }

    public final void remove(DialogV2 model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.stack.remove(model);
    }

    public static final class Companion {
        public final ModelAndActionSheetStack obtain(String str) {
            if (str != null && str.length() != 0) {
                ConcurrentHashMap<String, ModelAndActionSheetStack> concurrentHashMap = ModelAndActionSheetStack.stackMap;
                ModelAndActionSheetStack modelAndActionSheetStack = concurrentHashMap.get(str);
                if (modelAndActionSheetStack == null) {
                    ModelAndActionSheetStack modelAndActionSheetStack2 = new ModelAndActionSheetStack();
                    concurrentHashMap.put(str, modelAndActionSheetStack2);
                    return modelAndActionSheetStack2;
                }
                return modelAndActionSheetStack;
            }
            return null;
        }
    }

    private final void init(final BdpAppContext bdpAppContext, FrameLayout frameLayout) {
        if (this.inited) {
            return;
        }
        this.inited = true;
        ((MiniAppViewService) bdpAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().addDispatchBackPressedHandler(new PriorityDispatchBackPressedHandler() { // from class: com.tt.miniapp.modal.ModelAndActionSheetStack.init.1
            @Override // com.tt.frontendapiinterface.PriorityDispatchBackPressedHandler
            public boolean dispatchBackPressed() {
                DialogV2 dialogV2Poll = ModelAndActionSheetStack.this.stack.poll();
                if (dialogV2Poll == null) {
                    return false;
                }
                dialogV2Poll.dismiss();
                return true;
            }

            {
                super(0);
            }
        });
        final WeakReference weakReference = new WeakReference(frameLayout);
        ((MiniAppViewService) bdpAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().getAppbrandHomePage().addStateChangeListener(new LiftLayout.StateChangeListener() { // from class: com.tt.miniapp.modal.ModelAndActionSheetStack.init.2
            @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
            public void onClose() {
            }

            @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
            public void onDraggingEnd() {
            }

            @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
            public void onDraggingStart() {
            }

            @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
            public void onFullScreen(int i) {
                FrameLayout frameLayout2 = weakReference.get();
                if (frameLayout2 != null) {
                    this.applyOffset(bdpAppContext.getApplicationContext(), frameLayout2, 0);
                }
            }

            @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
            public void onHalfScreen(int i) {
                FrameLayout frameLayout2 = weakReference.get();
                if (frameLayout2 != null) {
                    this.applyOffset(bdpAppContext.getApplicationContext(), frameLayout2, i);
                }
            }

            @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
            public void onHalDragging(int i, int i2) {
                FrameLayout frameLayout2 = weakReference.get();
                if (frameLayout2 != null) {
                    this.applyOffset(bdpAppContext.getApplicationContext(), frameLayout2, i);
                }
            }
        });
        ((MiniAppViewService) bdpAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().addStartPageListener(new OnStartPageListener() { // from class: com.tt.miniapp.modal.ModelAndActionSheetStack.init.3
            @Override // com.tt.frontendapiinterface.OnStartPageListener
            public void onStartPage() {
                BdpLogger.i("ModelAndActionSheetStac", "onStartPage, close all dialog");
                while (!ModelAndActionSheetStack.this.stack.isEmpty()) {
                    DialogV2 dialogV2Poll = ModelAndActionSheetStack.this.stack.poll();
                    if (dialogV2Poll != null) {
                        dialogV2Poll.dismiss();
                    }
                }
            }
        });
    }

    public final void applyOffset(Application application, FrameLayout frameLayout, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applyOffset ");
        sb.append(i);
        BdpLogger.i("ModelAndActionSheetStac", StringBuilderCache.release(sb));
        if (i > 0) {
            i += (int) UIUtils.dip2Px(application, 52.0f);
        }
        if (frameLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        }
        marginLayoutParams.topMargin = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams);
        frameLayout.requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void prepare(final BdpAppContext appContext, final FrameLayout container, DialogV2 modalDialog) {
        AppbrandSinglePage currentPage;
        LiftLayout mContentView;
        int globalVisibleRectTopOffset;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(modalDialog, "modalDialog");
        init(appContext, container);
        offer(modalDialog);
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) appContext.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null && (mContentView = currentPage.getMContentView()) != null && (globalVisibleRectTopOffset = (int) mContentView.getGlobalVisibleRectTopOffset()) > 0) {
            applyOffset(appContext.getApplicationContext(), container, globalVisibleRectTopOffset);
        }
        if (modalDialog instanceof IAdaptSizeChange) {
            ((IAdaptSizeChange) modalDialog).registerAdaptSizeChangeCallback(new AdaptSizeChangeCallback() { // from class: com.tt.miniapp.modal.ModelAndActionSheetStack.prepare.1
                @Override // com.tt.miniapp.modal.AdaptSizeChangeCallback
                public void adaptSizeChange() {
                    AppbrandSinglePage currentPage2;
                    LiftLayout mContentView2;
                    int globalVisibleRectTopOffset2;
                    AppbrandViewWindowBase topNormalViewWindow2 = ((MiniAppViewService) appContext.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
                    if (topNormalViewWindow2 != null && (currentPage2 = topNormalViewWindow2.getCurrentPage()) != null && (mContentView2 = currentPage2.getMContentView()) != null && (globalVisibleRectTopOffset2 = (int) mContentView2.getGlobalVisibleRectTopOffset()) > 0) {
                        this.applyOffset(appContext.getApplicationContext(), container, globalVisibleRectTopOffset2);
                    }
                }
            });
        }
    }
}
