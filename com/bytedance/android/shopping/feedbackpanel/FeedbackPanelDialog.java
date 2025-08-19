package com.bytedance.android.shopping.feedbackpanel;

import X.C0DDX;
import X.C0DUH;
import X.C0DUJ;
import X.C0DUL;
import X.C0DUM;
import X.C321390Cc2;
import X.C339710DDi;
import X.InterfaceC339660DDd;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.feedbackpanel.enums.OperatePanelType;
import com.bytedance.android.shopping.feedbackpanel.enums.WhereType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class FeedbackPanelDialog extends DialogFragment implements InterfaceC339660DDd {
    public static final C0DUM Companion = new Object() { // from class: X.0DUM
    };
    public C0DUL boardListener;
    public LinearLayout bottomViewContainer;
    public C0DDX data;
    public boolean isShow;
    public ImageView panelCloseIcon;
    public int panelHeight;
    public RecyclerView panelRV;
    public TextView panelTitle;
    public ConstraintLayout rootContainer;
    public FrameLayout topViewContainer;
    public final Lazy panelRVAdapter$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(397));
    public final Lazy linearLayoutManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 584));

    private final LinearLayoutManager getLinearLayoutManager() {
        return (LinearLayoutManager) this.linearLayoutManager$delegate.getValue();
    }

    private final C0DUH getPanelRVAdapter() {
        return (C0DUH) this.panelRVAdapter$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C0DUL c0dul = this.boardListener;
        if (c0dul != null) {
            c0dul.onResume();
        }
    }

    @Override // X.InterfaceC339660DDd
    public void panelDismiss() {
        if (!this.isShow) {
            return;
        }
        this.isShow = false;
        operatePanel(OperatePanelType.CLOSE);
    }

    private final List<C0DUJ> convertData() {
        List<C339710DDi> list;
        ArrayList arrayList = new ArrayList();
        C0DDX c0ddx = this.data;
        if (c0ddx != null && (list = c0ddx.LIZJ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<C0DUJ> list2 = ((C339710DDi) it.next()).LIZ;
                int size = list2.size();
                int size2 = list2.size();
                for (int i = 0; i < size2; i++) {
                    if (size == 1) {
                        list2.get(i).LIZLLL = WhereType.GROUP_ONLY_ONE;
                    } else if (i == 0) {
                        list2.get(i).LIZLLL = WhereType.GROUP_TOP;
                    } else if (i == size - 1) {
                        list2.get(i).LIZLLL = WhereType.GROUP_BOTTOM;
                    } else {
                        list2.get(i).LIZLLL = WhereType.GROUP_MID;
                    }
                    arrayList.add(list2.get(i));
                }
            }
        }
        return arrayList;
    }

    private final void initRV() {
        RecyclerView recyclerView = this.panelRV;
        if (recyclerView != null) {
            recyclerView.setAdapter(getPanelRVAdapter());
            recyclerView.setLayoutManager(getLinearLayoutManager());
            final List<C0DUJ> itemDataList = convertData();
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(itemDataList) { // from class: X.0DUG
                public final List<C0DUJ> a;
                public final int b;

                {
                    Intrinsics.checkNotNullParameter(itemDataList, "itemDataList");
                    this.a = itemDataList;
                    this.b = C357840Dtj.LIZIZ(8);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    WhereType whereType;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    if (childAdapterPosition > 0 && childAdapterPosition < this.a.size()) {
                        C0DUJ c0duj = (C0DUJ) CollectionsKt___CollectionsKt.getOrNull(this.a, childAdapterPosition);
                        WhereType whereType2 = null;
                        if (c0duj != null) {
                            whereType = c0duj.LIZLLL;
                        } else {
                            whereType = null;
                        }
                        if (whereType != WhereType.GROUP_BOTTOM) {
                            if (c0duj != null) {
                                whereType2 = c0duj.LIZLLL;
                            }
                            if (whereType2 != WhereType.GROUP_ONLY_ONE) {
                                return;
                            }
                        }
                        outRect.bottom = this.b;
                    }
                }
            });
            getPanelRVAdapter().b = this.boardListener;
            C0DUH panelRVAdapter = getPanelRVAdapter();
            panelRVAdapter.getClass();
            Intrinsics.checkNotNullParameter(itemDataList, "itemDataList");
            ((ArrayList) panelRVAdapter.a).addAll(itemDataList);
            getPanelRVAdapter().notifyDataSetChanged();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f12048a);
    }

    @Override // X.InterfaceC339660DDd
    public void panelShow(FragmentManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (!this.isShow && this.panelHeight > 0) {
            this.isShow = true;
            super.show(manager, "");
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setDimAmount(0.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 67108864);
        }
        return dialogOnCreateDialog;
    }

    private final void operatePanel(final OperatePanelType operatePanelType) {
        float f;
        C0DUL c0dul;
        if (operatePanelType == OperatePanelType.CLOSE && (c0dul = this.boardListener) != null) {
            c0dul.LIZLLL(true);
        }
        float[] fArr = new float[2];
        OperatePanelType operatePanelType2 = OperatePanelType.SHOW;
        float f2 = 0.0f;
        if (operatePanelType == operatePanelType2) {
            f = 0.0f;
        } else {
            f = this.panelHeight * 1.0f;
        }
        fArr[0] = f;
        if (operatePanelType == operatePanelType2) {
            f2 = this.panelHeight * 1.0f;
        }
        fArr[1] = f2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 8));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: com.bytedance.android.shopping.feedbackpanel.FeedbackPanelDialog$operatePanel$1$2
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ConstraintLayout constraintLayout = this.a.rootContainer;
                if (constraintLayout != null) {
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(constraintLayout, new View.OnTouchListener() { // from class: X.0DUO
                        @Override // android.view.View.OnTouchListener
                        public final boolean onTouch(View view, MotionEvent motionEvent) {
                            return true;
                        }
                    });
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(animation, "animation");
                ConstraintLayout constraintLayout = this.a.rootContainer;
                if (constraintLayout != null) {
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(constraintLayout, new View.OnTouchListener() { // from class: X.0DUN
                        @Override // android.view.View.OnTouchListener
                        public final boolean onTouch(View view, MotionEvent motionEvent) {
                            return false;
                        }
                    });
                }
                if (operatePanelType == OperatePanelType.SHOW) {
                    C0DUL c0dul2 = this.a.boardListener;
                    if (c0dul2 != null) {
                        c0dul2.onPanelShow();
                        return;
                    }
                    return;
                }
                C0DUL c0dul3 = this.a.boardListener;
                if (c0dul3 != null) {
                    c0dul3.LIZLLL(false);
                }
                try {
                    super/*androidx.fragment.app.DialogFragment*/.dismiss();
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.feedbackpanel.FeedbackPanelDialog$operatePanel$1$2", "onAnimationEnd", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
            }
        });
        valueAnimatorOfFloat.setDuration(260L);
        valueAnimatorOfFloat.start();
    }

    private final void initView(View view) {
        String str;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rmz);
        this.rootContainer = constraintLayout;
        C0DUL c0dul = this.boardListener;
        if (c0dul != null) {
            c0dul.LIZIZ(constraintLayout);
        }
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v8x);
        this.topViewContainer = frameLayout;
        if (frameLayout != null) {
            C0DUL c0dul2 = this.boardListener;
            if (c0dul2 != null) {
                c0dul2.LIZJ(frameLayout);
            }
            C321390Cc2.LIZIZ(frameLayout, null, null, new ALambdaS891S0100000_7(this, 378));
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.bottomMargin = this.panelHeight;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams);
            }
        }
        this.bottomViewContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a8u);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o3h);
        this.panelTitle = textView;
        if (textView != null) {
            C0DDX c0ddx = this.data;
            if (c0ddx == null || (str = c0ddx.LIZ) == null) {
                str = "";
            }
            textView.setText(str);
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s1z);
        this.panelCloseIcon = imageView;
        if (imageView != null) {
            C321390Cc2.LIZIZ(imageView, null, null, new ALambdaS891S0100000_7(this, 379));
        }
        this.panelRV = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o2_);
    }

    public final void bind(C0DDX data, C0DUL c0dul) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.boardListener = c0dul;
        this.panelHeight = data.LIZIZ;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        initRV();
        operatePanel(OperatePanelType.SHOW);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0d29, viewGroup, false);
    }
}
