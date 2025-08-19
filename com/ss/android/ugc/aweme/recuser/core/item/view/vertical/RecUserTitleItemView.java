package com.ss.android.ugc.aweme.recuser.core.item.view.vertical;

import X.C05AE;
import X.C0XNL;
import X.C100K;
import X.C100M;
import X.C104P;
import X.C105D;
import X.C105V;
import X.C192285104i;
import X.C19323110by;
import Y.ACListenerS50S0200000_38;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView;
import com.ss.android.ugc.aweme.recuser.core.utils.RecUserUtilsKt;
import com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class RecUserTitleItemView extends AbsRecUserItemView<C100M> {
    public final C105V e;
    public final String f;
    public final View g;
    public final TextView h;
    public final FrameLayout i;
    public final FrameLayout j;
    public final View k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final C19323110by f11951m;
    public final LifecycleOwner n;

    private final RecUserViewModel getRecUserViewModel() {
        return (RecUserViewModel) this.f11951m.getValue();
    }

    public final void LIZLLL() {
        this.j.setVisibility(8);
        RecUserViewModel recUserViewModel = getRecUserViewModel();
        if (recUserViewModel.f.LIZIZ()) {
            RecUserUtilsKt.LIZ(recUserViewModel.e, null);
        }
        recUserViewModel.Zk1();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRecUserExit(C105D event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == hashCode()) {
            LIZLLL();
            return;
        }
        String str = event.LIZIZ;
        if (str == null || StringsKt__StringsKt.isBlank(str) || !Intrinsics.areEqual(event.LIZIZ, getRecUserContext().b.LJFF.LJIIJ)) {
            return;
        }
        LIZLLL();
        RelationService.INSTANCE.recUserService().LIZ(event.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.it.v.ver5.RecUserTitleItemView", "com_ss_android_ugc_aweme_recuser_core_item_view_vertical_RecUserTitleItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView
    public final void LIZ(C100K c100k) {
        int i;
        String stringValue;
        C100M data = (C100M) c100k;
        Intrinsics.checkNotNullParameter(data, "data");
        View view = this.g;
        boolean z = false;
        if (this.e.LJI) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        TextView textView = this.h;
        if (data.a == 1) {
            stringValue = this.e.LIZLLL;
        } else {
            stringValue = this.e.LJ;
            if (stringValue == null || !(!StringsKt__StringsKt.isBlank(stringValue))) {
                stringValue = SettingsManager.getInstance().getStringValue("recommend_list_title_text", "可能认识的人");
                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            }
        }
        textView.setText(stringValue);
        FrameLayout frameLayout = this.i;
        if (this.e.LJIIIZ && data.a == 0) {
            z = true;
        }
        ViewExtentionKt.LIZIZ(frameLayout, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecUserTitleItemView(C192285104i recUserContext) {
        super(recUserContext);
        Intrinsics.checkNotNullParameter(recUserContext, "recUserContext");
        LayoutInflater.from(recUserContext.a).inflate(R.layout.__res_0x7f0d2cb6, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -2));
        C104P c104p = recUserContext.b;
        C105V c105v = c104p.LJ.LIZJ;
        this.e = c105v;
        this.f = c104p.LIZLLL.LIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.line);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.h = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.une);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uoc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.i = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vzk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        FrameLayout frameLayout2 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.j = frameLayout2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nfy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.root);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vx1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(RecUserViewModel.class);
        this.f11951m = new C19323110by(orCreateKotlinClass, new ALambdaS869S0100000_38(orCreateKotlinClass, 684), new ALambdaS869S0100000_38(recUserContext, 685), new ALambdaS869S0100000_38(recUserContext, 686), null);
        LifecycleOwner lifecycleOwner = recUserContext.b.LJ.LIZ;
        this.n = lifecycleOwner;
        frameLayout.setVisibility(0);
        ViewExtensionFunctionsKt.onDebounceClick(500L, frameLayout, new ALambdaS890S0100000_6(this, 703));
        if (c105v.LIZJ) {
            frameLayout2.setVisibility(0);
            C05AE.LIZ(frameLayout2, "关闭");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new ACListenerS50S0200000_38(this, recUserContext, 24));
        int i = c105v.LJFF;
        if (i != 13) {
            textView.setTextSize(i);
        }
        int i2 = c105v.LJIIIIZZ;
        if (i2 > 0) {
            ViewExtensionFunctionsKt.setMarginCompat(textView, i2, -1, -1, -1);
        }
        if (c105v.LJII > 0) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.getLayoutParams();
            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c105v.LJII, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, layoutParams);
        }
        int i3 = c105v.LIZIZ;
        if (i3 != 1) {
            if (i3 == 2) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060097));
                imageView.setImageResource(R.drawable.__res_0x7f08340d);
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060097));
            }
        } else {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse3));
            imageView.setImageResource(R.drawable.__res_0x7f08340f);
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse3));
        }
        if (lifecycleOwner != null) {
            EventBusWrapper.safeRegisterOnCreate(this, lifecycleOwner);
        }
    }
}
