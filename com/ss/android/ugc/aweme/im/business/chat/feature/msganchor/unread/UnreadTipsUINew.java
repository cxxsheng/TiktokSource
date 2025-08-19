package com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.unread;

import X.C1435805cv;
import X.C1720360ulD;
import X.C1720380ulF;
import X.C1720520ulT;
import X.C2286508qq;
import X.C308080Bvf;
import X.InterfaceC1709380uTV;
import X.InterfaceC1715960ue7;
import X.InterfaceC1728110uxi;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.MessageAnchorUI;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.DrawerStateEnum;
import com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarApi;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public class UnreadTipsUINew extends MessageAnchorUI<UnreadTipsLogicNew, C1720360ulD> implements UnreadTipsApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1720380ulF Companion;
    public final InterfaceC1715960ue7 actionParam;
    public boolean flagOfShowUnreadTips;
    public final Context mContext;
    public final Lazy mImageRotateAnimation$delegate;
    public DmtTextView mUnreadMessageCount;
    public ImageView mUnreadMessageImage;
    public View mUnreadMessageTips;
    public boolean marginWithTopBar;
    public final ReadOnlyProperty topBarApi$delegate;
    public boolean usePriority;

    /* renamed from: getActionParam, reason: collision with other method in class */
    public InterfaceC1715960ue7 m873getActionParam() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1ce5;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.MessageAnchorUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.unread.UnreadTipsApi
    public boolean getFlagOfShowUnreadTips() {
        return this.flagOfShowUnreadTips;
    }

    public final boolean getUsePriority() {
        return this.usePriority;
    }

    public /* bridge */ /* synthetic */ InterfaceC1709380uTV getActionParam() {
        m873getActionParam();
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1720360ulD initialState() {
        return new C1720360ulD(6);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        setFlagOfShowUnreadTips(true);
    }

    private final TopBarApi getTopBarApi() {
        return (TopBarApi) this.topBarApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final Animation getMImageRotateAnimation() {
        Object value = this.mImageRotateAnimation$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Animation) value;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public UnreadTipsLogicNew provideLogic() {
        UnreadTipsLogicNew unreadTipsLogicNew = new UnreadTipsLogicNew(getInjectionAware());
        unreadTipsLogicNew.setUsePriority(this.usePriority);
        return unreadTipsLogicNew;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0ulF] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UnreadTipsUINew.class, "topBarApi", "getTopBarApi()Lcom/ss/android/ugc/aweme/im/business/chat/foundation/topbar/TopBarApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Object() { // from class: X.0ulF
        };
    }

    private final void adapterTopBarHeight() {
        LiveData<Integer> expandStatus;
        LiveData<Boolean> showStatus;
        TopBarApi topBarApi = getTopBarApi();
        if (topBarApi != null && (showStatus = topBarApi.getShowStatus()) != null) {
            showStatus.observe(getLifecycleOwner(), new C2286508qq(new ALambdaS918S0100000_34(this, 369)));
        }
        TopBarApi topBarApi2 = getTopBarApi();
        if (topBarApi2 != null && (expandStatus = topBarApi2.getExpandStatus()) != null) {
            expandStatus.observe(getLifecycleOwner(), new C2286508qq(new ALambdaS918S0100000_34(this, 370)));
        }
    }

    public final void hideUnreadMessageTips() {
        View view = this.mUnreadMessageTips;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUnreadMessageTips");
            view = null;
        }
        if (view.getVisibility() == 8) {
            return;
        }
        View view3 = this.mUnreadMessageTips;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUnreadMessageTips");
            view3 = null;
        }
        TranslateAnimation translateAnimationLIZIZ = C308080Bvf.LIZIZ(0.0f, view3.getWidth());
        View view4 = this.mUnreadMessageTips;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUnreadMessageTips");
            view4 = null;
        }
        view4.startAnimation(translateAnimationLIZIZ);
        View view5 = this.mUnreadMessageTips;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUnreadMessageTips");
        } else {
            view2 = view5;
        }
        UIUtils.setViewVisibility(view2, 8);
    }

    public final void updateVisibility() {
        LiveData<Integer> expandStatus;
        if (this.usePriority) {
            return;
        }
        View myView = getMyView();
        TopBarApi topBarApi = getTopBarApi();
        int i = 0;
        if (topBarApi != null && (expandStatus = topBarApi.getExpandStatus()) != null) {
            Integer value = expandStatus.getValue();
            int state = DrawerStateEnum.DrawerOpen.getState();
            if (value != null && value.intValue() == state) {
                i = 8;
            }
        }
        myView.setVisibility(i);
    }

    public final void updateTopMargin() {
        boolean zAreEqual;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Integer numValueOf;
        LiveData<Boolean> showStatus;
        if (this.usePriority) {
            return;
        }
        TopBarApi topBarApi = getTopBarApi();
        if (topBarApi != null && (showStatus = topBarApi.getShowStatus()) != null) {
            zAreEqual = Intrinsics.areEqual(showStatus.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        View view = null;
        if (zAreEqual) {
            View view2 = this.mUnreadMessageTips;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUnreadMessageTips");
                view2 = null;
            }
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                TopBarApi topBarApi2 = getTopBarApi();
                if (topBarApi2 != null) {
                    numValueOf = Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(topBarApi2.topBarHeight(), CameraPositionSearchWaitTime.DEFAULT));
                } else {
                    numValueOf = null;
                }
                int iCoerceAtMost = 300;
                if (numValueOf != null) {
                    iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(numValueOf.intValue(), 300);
                }
                marginLayoutParams2.topMargin = iCoerceAtMost;
                View view3 = this.mUnreadMessageTips;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mUnreadMessageTips");
                } else {
                    view = view3;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams2);
            }
            this.marginWithTopBar = true;
            return;
        }
        View view4 = this.mUnreadMessageTips;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUnreadMessageTips");
            view4 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = view4.getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams.topMargin = UnitExtKt.getDp2px(32.0f);
            View view5 = this.mUnreadMessageTips;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUnreadMessageTips");
            } else {
                view = view5;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
        this.marginWithTopBar = false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.unread.UnreadTipsApi
    public void setFlagOfShowUnreadTips(boolean z) {
        this.flagOfShowUnreadTips = z;
    }

    public final void setUsePriority(boolean z) {
        this.usePriority = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UnreadTipsUINew(InterfaceC1728110uxi ripsContext) {
        this(ripsContext, null);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._3um_res_0x7f0ac19e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mUnreadMessageTips = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._3uj_res_0x7f0ac19b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mUnreadMessageCount = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.mUnreadMessageImage = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._3uk_res_0x7f0ac19c);
        View view = this.mUnreadMessageTips;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUnreadMessageTips");
            view = null;
        }
        view.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 318));
        String str = C1720520ulT.LIZ;
        C1720520ulT.LIZLLL(0, view);
        getUiState().observe(getLifecycleOwner(), new C2286508qq(new ALambdaS918S0100000_34(this, 371)));
        if (!this.usePriority) {
            adapterTopBarHeight();
        }
    }

    public final void showUnreadMessageTips(long j) {
        String strRelease;
        String string;
        if (j > 99) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mContext.getResources().getString(R.string.__res_0x7f114c67));
            sb.append(" (");
            sb.append(this.mContext.getResources().getString(R.string.__res_0x7f114c62));
            sb.append(')');
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.mContext.getResources().getString(R.string.__res_0x7f114c67));
            sb2.append(" (");
            sb2.append(j);
            sb2.append(')');
            strRelease = StringBuilderCache.release(sb2);
        }
        View view = this.mUnreadMessageTips;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUnreadMessageTips");
            view = null;
        }
        DmtTextView dmtTextView = this.mUnreadMessageCount;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUnreadMessageCount");
            dmtTextView = null;
        }
        CharSequence text = dmtTextView.getText();
        if (text != null) {
            string = text.toString();
        } else {
            string = null;
        }
        C1435805cv.LIZJ(view, string);
        DmtTextView dmtTextView2 = this.mUnreadMessageCount;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUnreadMessageCount");
            dmtTextView2 = null;
        }
        dmtTextView2.setText(strRelease);
        View view3 = this.mUnreadMessageTips;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUnreadMessageTips");
            view3 = null;
        }
        if (view3.getVisibility() != 0) {
            View view4 = this.mUnreadMessageTips;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUnreadMessageTips");
                view4 = null;
            }
            view4.setVisibility(0);
            TranslateAnimation translateAnimationLIZIZ = C308080Bvf.LIZIZ(UIUtils.dip2Px(this.mContext, 120.0f), 0.0f);
            View view5 = this.mUnreadMessageTips;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUnreadMessageTips");
            } else {
                view2 = view5;
            }
            view2.startAnimation(translateAnimationLIZIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnreadTipsUINew(InterfaceC1728110uxi ripsContext, InterfaceC1715960ue7 interfaceC1715960ue7) {
        super(ripsContext, DisplayTiming.AfterFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.mContext = (Context) getInjectionAware().get(Context.class, null);
        this.topBarApi$delegate = getInjectionAware().LJI(this, TopBarApi.class, null);
        this.mImageRotateAnimation$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(353));
    }
}
