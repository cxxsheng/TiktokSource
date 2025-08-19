package com.bytedance.ies.ugc.aweme.book.book.share;

import X.C1075160dyZ;
import X.C10EY;
import X.C1261570ipE;
import X.C1345490l0a;
import X.C1349160l6V;
import X.C1349190l6Y;
import X.C1349230l6c;
import X.C19253910Ec;
import X.C2076007xz;
import X.C817760Vvn;
import X.C818860VxZ;
import X.InterfaceC1655406Tl;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS28S0300000_28;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS115S0100000_28;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS251S0300000_28;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class BookShareToDailyDialog extends Dialog implements Disposable, ByteXGenericLifecycleObserver {
    public static final C1349190l6Y Companion = new Object() { // from class: X.0l6Y
    };
    public static final String VERSION = "version";
    public final /* synthetic */ C1075160dyZ $$delegate_0;
    public final AtomicBoolean canceled;
    public boolean isPicFinish;
    public final Context mContext;
    public ShareTemplateView mShareTemplate;
    public final C1349230l6c shareParam;

    public void com_bytedance_ies_ugc_aweme_book_book_share_BookShareToDailyDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_ies_ugc_aweme_book_book_share_BookShareToDailyDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_ies_ugc_aweme_book_book_share_BookShareToDailyDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_ies_ugc_aweme_book_book_share_BookShareToDailyDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        this.$$delegate_0.dispose();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_ies_ugc_aweme_book_book_share_BookShareToDailyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return this.$$delegate_0.isDisposed();
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_ies_ugc_aweme_book_book_share_BookShareToDailyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_ies_ugc_aweme_book_book_share_BookShareToDailyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void register(Disposable disposable) {
        this.$$delegate_0.LIZ(disposable);
    }

    public final AtomicBoolean getCanceled() {
        return this.canceled;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    private final void handleLife() {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        Context context = this.mContext;
        if ((context instanceof AppCompatActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    private final void removeLife() {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        Context context = this.mContext;
        if ((context instanceof AppCompatActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        dispose();
        ShareTemplateView shareTemplateView = this.mShareTemplate;
        if (shareTemplateView != null) {
            EventCenter.unregisterJsEventSubscriber("bookShareTemplateFinish", shareTemplateView);
            EventCenter.unregisterJsEventSubscriber("bookShareTemplateUpdate", shareTemplateView);
            EventCenter.unregisterJsEventSubscriber("bookShareTemplateClose", shareTemplateView);
        }
        removeLife();
        super.dismiss();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().isPublishing()) {
            dismiss();
        }
    }

    private final void setWindowParams() {
        int fullScreenHeight = ScreenUtils.getFullScreenHeight(getContext()) - UIUtils.getStatusBarHeight(getContext());
        if (fullScreenHeight <= 0) {
            fullScreenHeight = -1;
        }
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, fullScreenHeight);
            window.setGravity(80);
            window.setBackgroundDrawableResource(R.color.transparent);
            window.getAttributes().gravity = 80;
        }
    }

    private final void handleCommentShareTitle() {
        if (this.shareParam.LJFF instanceof C19253910Ec) {
            View viewFindViewById = findViewById(com.ss.android.ugc.aweme.R.id.ok8);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            ViewExtensionsKt.LJIIIIZZ(viewFindViewById);
            ImageView imageView = (ImageView) findViewById(com.ss.android.ugc.aweme.R.id.olt);
            Intrinsics.checkNotNull(imageView);
            ViewExtensionsKt.LJIIIIZZ(imageView);
            imageView.setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), com.ss.android.ugc.aweme.R.color.__res_0x7f0611a0)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 1094));
            TextView textView = (TextView) findViewById(com.ss.android.ugc.aweme.R.id.oks);
            textView.setText(textView.getContext().getString(com.ss.android.ugc.aweme.R.string.__res_0x7f11504b));
            textView.setTextSize(17.0f);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), com.ss.android.ugc.aweme.R.color.__res_0x7f0611a0));
        }
    }

    private final void initView() {
        ShareTemplateView shareTemplateView = (ShareTemplateView) findViewById(com.ss.android.ugc.aweme.R.id.ok__res_0x7f0a618c);
        handleCommentShareTitle();
        DuxButton duxButton = (DuxButton) findViewById(com.ss.android.ugc.aweme.R.id.oke);
        View viewFindViewById = findViewById(com.ss.android.ugc.aweme.R.id.okf);
        this.mShareTemplate = shareTemplateView;
        if (shareTemplateView != null) {
            shareTemplateView.LJJ(this.shareParam, 1);
            ALambdaS859S0100000_28 aLambdaS859S0100000_28 = new ALambdaS859S0100000_28(this, 20);
            if (shareTemplateView.b) {
                aLambdaS859S0100000_28.invoke();
            }
            shareTemplateView.a = aLambdaS859S0100000_28;
            shareTemplateView.setCloseCallBack(new ALambdaS859S0100000_28(this, 21));
        }
        if (duxButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS28S0300000_28(duxButton, this, shareTemplateView, 0));
        }
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS16S0200000_2(viewFindViewById, this, 209));
        }
    }

    public final Map<String, String> getExtraInfo() {
        String strLJ;
        String str;
        C10EY c10ey = this.shareParam.LIZIZ;
        if (c10ey != null && (strLJ = c10ey.LJ()) != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Pair("book_id", this.shareParam.LIZ));
            String strLJI = this.shareParam.LIZIZ.LJI();
            String str2 = "";
            if (strLJI == null) {
                strLJI = "";
            }
            arrayList.add(new Pair("default_tab", strLJI));
            String strLJFF = this.shareParam.LIZIZ.LJFF();
            if (strLJFF != null) {
                str2 = strLJFF;
            }
            arrayList.add(new Pair("cid", str2));
            String strLIZIZ = C2076007xz.LIZIZ("aweme://book/detail?enter_from=diary&full_screen=true", arrayList);
            Pair[] pairArr = new Pair[3];
            StringBuilder sb = StringBuilderCache.get();
            if (strLJ.length() > 12) {
                StringBuilder sb2 = StringBuilderCache.get();
                String strSubstring = strLJ.substring(0, 12);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb2.append(strSubstring);
                sb2.append("...");
                strLJ = StringBuilderCache.release(sb2);
            }
            sb.append(strLJ);
            sb.append(C817760Vvn.LJFF(com.ss.android.ugc.aweme.R.string.__res_0x7f115037));
            pairArr[0] = new Pair("jumpTitle", StringBuilderCache.release(sb));
            Intrinsics.checkNotNull(strLIZIZ);
            pairArr[1] = new Pair("jumpUrl", strLIZIZ);
            if (this.shareParam.LJFF instanceof C19253910Ec) {
                str = "240800";
            } else {
                str = "240100";
            }
            pairArr[2] = new Pair("version", str);
            return MapsKt__MapsKt.mutableMapOf(pairArr);
        }
        return new LinkedHashMap();
    }

    public static void INVOKESPECIAL_com_bytedance_ies_ugc_aweme_book_book_share_BookShareToDailyDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_ies_ugc_aweme_book_book_share_BookShareToDailyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(BookShareToDailyDialog bookShareToDailyDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(bookShareToDailyDialog, false);
        }
        bookShareToDailyDialog.com_bytedance_ies_ugc_aweme_book_book_share_BookShareToDailyDialog__hide$___twin___();
    }

    public static void com_bytedance_ies_ugc_aweme_book_book_share_BookShareToDailyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(BookShareToDailyDialog bookShareToDailyDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(bookShareToDailyDialog, true);
        }
        bookShareToDailyDialog.com_bytedance_ies_ugc_aweme_book_book_share_BookShareToDailyDialog__onStart$___twin___();
    }

    public static void com_bytedance_ies_ugc_aweme_book_book_share_BookShareToDailyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(BookShareToDailyDialog bookShareToDailyDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(bookShareToDailyDialog, false);
        }
        bookShareToDailyDialog.com_bytedance_ies_ugc_aweme_book_book_share_BookShareToDailyDialog__onStop$___twin___();
    }

    public void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        C1075160dyZ c1075160dyZ = this.$$delegate_0;
        c1075160dyZ.getClass();
        c1075160dyZ.LIZ(disposable);
    }

    public final void handleFailed(String str) {
        DmtToast.makeNeutralToast(getContext(), com.ss.android.ugc.aweme.R.string.__res_0x7f115039).show();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d2156);
        initView();
        setWindowParams();
        handleLife();
    }

    public final void dismissDialog(Dialog dialog) {
        ContextWrapper contextWrapper;
        Context context = dialog.getContext();
        Context baseContext = null;
        if ((context instanceof ContextWrapper) && (contextWrapper = (ContextWrapper) context) != null) {
            baseContext = contextWrapper.getBaseContext();
        }
        if (dialog.isShowing()) {
            if (baseContext instanceof Activity) {
                if (!((Activity) baseContext).isFinishing()) {
                    dialog.dismiss();
                    return;
                }
                return;
            }
            dialog.dismiss();
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0l6V] */
    public final void gotoPublish(ShareTemplateView shareTemplateView) {
        final ViewGroup selectView;
        if (shareTemplateView != null && (selectView = shareTemplateView.getSelectView()) != null) {
            final FragmentActivity fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(getContext());
            if (fragmentActivityTryAsFragmentActivity == null) {
                handleFailed("no activity found");
                return;
            }
            C1345490l0a c1345490l0a = DoubleBallLoadingDialog.Companion;
            DoubleBallLoadingDialog.CancelType cancelType = DoubleBallLoadingDialog.CancelType.VISIBLE;
            InterfaceC1655406Tl interfaceC1655406Tl = new InterfaceC1655406Tl() { // from class: X.0l6W
                @Override // X.InterfaceC1655406Tl
                public final void LIZ() {
                    this.LIZ.getCanceled().set(true);
                }
            };
            c1345490l0a.getClass();
            final DoubleBallLoadingDialog doubleBallLoadingDialogLIZIZ = C1345490l0a.LIZIZ(fragmentActivityTryAsFragmentActivity, cancelType, interfaceC1655406Tl);
            doubleBallLoadingDialogLIZIZ.setMessage(C817760Vvn.LJFF(com.ss.android.ugc.aweme.R.string.__res_0x7f111aec));
            final Ref.LongRef longRef = new Ref.LongRef();
            ?? r2 = new VideoShareToDailyListener() { // from class: X.0l6V
                @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                public final void onStart() {
                }

                @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                public final void onAnyFail() {
                    this.LIZ.dismissDialog(doubleBallLoadingDialogLIZIZ);
                    this.LIZ.handleFailed("publish failed");
                }

                @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                public final boolean onAllReady() {
                    this.LIZ.dismissDialog(doubleBallLoadingDialogLIZIZ);
                    return this.LIZ.getCanceled().get();
                }

                @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                public final void onBeforeCompose(Object obj) {
                    VideoShareToDailyListener.DefaultImpls.onBeforeCompose(this, obj);
                }

                @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                public final void onProgress(final int i) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - longRef.element > 200) {
                        FragmentActivity fragmentActivity = fragmentActivityTryAsFragmentActivity;
                        final DoubleBallLoadingDialog doubleBallLoadingDialog = doubleBallLoadingDialogLIZIZ;
                        TimonTransmit.android_app_Activity_runOnUiThread(fragmentActivity, new Runnable() { // from class: X.0l6X
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                doubleBallLoadingDialog.setProgress(i);
                            }
                        });
                        longRef.element = jCurrentTimeMillis;
                    }
                }
            };
            Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.02M0
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<String> emitter) {
                    Object objCreateFailure;
                    boolean zSaveBitmapToSD;
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("share_book_");
                    sb.append(strValueOf);
                    sb.append(".png");
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(fragmentActivityTryAsFragmentActivity));
                    sb2.append("/share_book/");
                    String strRelease2 = StringBuilderCache.release(sb2);
                    File file = new File(strRelease2, strRelease);
                    View view = selectView;
                    try {
                        if (!file.exists()) {
                            zSaveBitmapToSD = BitmapUtils.saveBitmapToSD(C10922048v.LIZ(view), strRelease2, strRelease);
                        } else {
                            zSaveBitmapToSD = true;
                        }
                        objCreateFailure = Boolean.valueOf(zSaveBitmapToSD);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.boo.boo.sha.ShareUtils$saveBitmap$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1873isSuccessimpl(objCreateFailure)) {
                        if (((Boolean) objCreateFailure).booleanValue()) {
                            emitter.onNext(file.getAbsolutePath());
                        } else {
                            emitter.onError(new Exception("save bitmap failed"));
                        }
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        emitter.onError(thM1869exceptionOrNullimpl);
                    }
                    emitter.onComplete();
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            Disposable disposableSubscribe = CommonUtilsKt.LJJIFFI(observableCreate).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS251S0300000_28(this, fragmentActivityTryAsFragmentActivity, (C1349160l6V) r2, 0), 12), new AConsumerS115S0100000_28((Function1) new ALambdaS501S0200000_28(this, doubleBallLoadingDialogLIZIZ, 4), 12));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            autoDispose(disposableSubscribe);
            return;
        }
        handleFailed("get select view failed");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookShareToDailyDialog(Context mContext, C1349230l6c shareParam) {
        super(mContext, com.ss.android.ugc.aweme.R.style.__res_0x7f1204ab);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(shareParam, "shareParam");
        this.$$delegate_0 = new C1075160dyZ();
        this.mContext = mContext;
        this.shareParam = shareParam;
        this.canceled = new AtomicBoolean(false);
    }
}
