package com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.social.groot;

import X.C04AB;
import X.C0GA0;
import X.C0XNL;
import X.C769880U1v;
import X.InterfaceC756880Tfn;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.groot.GrootStickerModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.social.groot.GrootStickerEditingLayout;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.data.GrootDetailInfoStruct;
import com.ss.android.ugc.aweme.sticker.data.GrootModelResultStruct;
import com.ss.android.ugc.aweme.sticker.interact.animator.SocialTouchableEditText;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerEditingLayout;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.ALambdaS20S1101000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use GrootStickerEditComponent instead", replaceWith = @ReplaceWith(expression = "GrootStickerEditComponent", imports = {}))
/* loaded from: classes11.dex */
public class GrootStickerEditingLayout extends BaseSocialStickerEditingLayout<GrootDetailInfoStruct> {

    /* renamed from: m, reason: collision with root package name */
    public ViewPager f12437m;
    public C769880U1v n;
    public Button o;
    public RelativeLayout p;
    public CheckBox q;
    public ViewGroup r;
    public FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12438t;
    public boolean u;
    public VideoPublishEditModel v;

    public final void setUnRecognizedUIFeatures(C0GA0 c0ga0) {
    }

    private final Typeface getEditTextTypeface() {
        return (Typeface) this.f12438t.getValue();
    }

    public final int getBottomPanelMaxHeight() {
        RelativeLayout relativeLayout = this.p;
        RelativeLayout relativeLayout2 = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBottomPanelLayout");
            relativeLayout = null;
        }
        if (relativeLayout.getHeight() == 0) {
            return (int) UIUtils.dip2Px(getContext(), 412.0f);
        }
        RelativeLayout relativeLayout3 = this.p;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBottomPanelLayout");
        } else {
            relativeLayout2 = relativeLayout3;
        }
        return relativeLayout2.getHeight();
    }

    public final void setModel(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.v = model;
    }

    public static void LIZLLL(EventMapBuilder eventMapBuilder) {
        eventMapBuilder.appendParam("enter_from", "video_edit_page");
        eventMapBuilder.appendParam("prop_id", "1148586");
        eventMapBuilder.appendParam("is_sticker", ProfileManager.VERSION);
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerEditingLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.so.gro1.GrootStickerEditingLayout", "com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_social_groot_GrootStickerEditingLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrootStickerEditingLayout(Context context) throws Resources.NotFoundException {
        super(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f12438t = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 44));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060549);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06054a);
        getResources().getDrawable(R.drawable.__res_0x7f080b99);
        Drawable drawable = getResources().getDrawable(R.drawable.__res_0x7f082402);
        if (drawable != null) {
            SpannableString spannableString = new SpannableString(" ");
            drawable.setBounds(0, 0, (int) C04AB.LIZIZ(getContext(), 18.0f), (int) C04AB.LIZIZ(getContext(), (drawable.getIntrinsicHeight() / drawable.getIntrinsicWidth()) * 18.0f));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ImageSpan(drawable), 0, 1, 34);
        }
        this.u = true;
    }

    public final void LJ(String str) {
        GrootStickerModel grootStickerModel;
        GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct;
        GrootStickerModel grootStickerModel2;
        GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct2;
        GrootStickerModel grootStickerModel3;
        GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct3;
        C769880U1v c769880U1v = this.n;
        Boolean boolValueOf = null;
        if (c769880U1v == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c769880U1v = null;
        }
        if (c769880U1v.d != c769880U1v.c.size() - 1) {
            C769880U1v c769880U1v2 = this.n;
            if (c769880U1v2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c769880U1v2 = null;
            }
            GrootDetailInfoStruct grootDetailInfoStruct = c769880U1v2.c.get(c769880U1v2.d);
            grootDetailInfoStruct.setSpecific(this.u);
            C769880U1v c769880U1v3 = this.n;
            if (c769880U1v3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c769880U1v3 = null;
            }
            if (c769880U1v3.d != c769880U1v3.c.size() - 1) {
                VideoPublishEditModel videoPublishEditModel = this.v;
                if (videoPublishEditModel != null && (grootStickerModel3 = videoPublishEditModel.grootStickerModel) != null && (grootModelResultStruct3 = grootStickerModel3.getGrootModelResultStruct()) != null) {
                    grootModelResultStruct3.setReviewGrootInfo(grootDetailInfoStruct);
                }
                VideoPublishEditModel videoPublishEditModel2 = this.v;
                if (videoPublishEditModel2 != null && (grootStickerModel2 = videoPublishEditModel2.grootStickerModel) != null && (grootModelResultStruct2 = grootStickerModel2.getGrootModelResultStruct()) != null) {
                    grootModelResultStruct2.setAllowGrootResearch(this.u);
                }
            }
            BaseSocialStickerInputView<GrootDetailInfoStruct> mInputView = getMInputView();
            if (mInputView != null) {
                C769880U1v c769880U1v4 = this.n;
                if (c769880U1v4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c769880U1v4 = null;
                }
                mInputView.setCurModel(c769880U1v4.c.get(c769880U1v4.d));
                SocialTouchableEditText mEditTextView = mInputView.getMEditTextView();
                C769880U1v c769880U1v5 = this.n;
                if (c769880U1v5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c769880U1v5 = null;
                }
                mEditTextView.setText(c769880U1v5.c.get(c769880U1v5.d).getSpeciesName());
            }
        }
        VideoPublishEditModel videoPublishEditModel3 = this.v;
        if (videoPublishEditModel3 != null && (grootStickerModel = videoPublishEditModel3.grootStickerModel) != null && (grootModelResultStruct = grootStickerModel.getGrootModelResultStruct()) != null) {
            boolValueOf = Boolean.valueOf(grootModelResultStruct.isAllowGrootResearch());
        }
        boolean zAreEqual = Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
        CreativeMonitorExperiment.LJII("groot_prop_species_layer_confirm", new ALambdaS20S1101000_18(this, zAreEqual ? 1 : 0, str, 5));
        VideoPublishEditModel videoPublishEditModel4 = this.v;
        if (videoPublishEditModel4 != null && videoPublishEditModel4.getHasRecordGrootData()) {
            CreativeMonitorExperiment.LJII("confirm_species_card", new ALambdaS20S1101000_18(this, zAreEqual ? 1 : 0, str, 6));
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerEditingLayout
    public void LIZJ(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2df3, this);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.r = viewGroup;
        RelativeLayout relativeLayout = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.znt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f12437m = (ViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup2 = this.r;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.d5y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.o = (Button) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup3 = this.r;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup3 = null;
        }
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.b5b), "findViewById(...)");
        ViewGroup viewGroup4 = this.r;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup4 = null;
        }
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.title), "findViewById(...)");
        ViewGroup viewGroup5 = this.r;
        if (viewGroup5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup5 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.checkbox);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.q = (CheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        ViewGroup viewGroup6 = this.r;
        if (viewGroup6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup6 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.b_g_res_0x7f0a12ae);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.p = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        ViewGroup viewGroup7 = this.r;
        if (viewGroup7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup7 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id.v9__res_0x7f0a9185);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.s = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        Intrinsics.checkNotNull(context);
        ViewPager viewPager = this.f12437m;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager = null;
        }
        C769880U1v c769880U1v = new C769880U1v(context, viewPager);
        this.n = c769880U1v;
        c769880U1v.e = new InterfaceC756880Tfn() { // from class: X.0Tfm
            @Override // X.InterfaceC756880Tfn
            public final void LIZ(String speciesName) {
                Intrinsics.checkNotNullParameter(speciesName, "speciesName");
                BaseSocialStickerInputView<GrootDetailInfoStruct> mInputView = this.LIZ.getMInputView();
                if (mInputView != null) {
                    GrootStickerEditingLayout grootStickerEditingLayout = this.LIZ;
                    mInputView.getMEditTextView().setText(speciesName);
                    C769880U1v c769880U1v2 = grootStickerEditingLayout.n;
                    if (c769880U1v2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        c769880U1v2 = null;
                    }
                    mInputView.setCurModel(c769880U1v2.c.get(c769880U1v2.d));
                }
                this.LIZ.invalidate();
                GrootStickerEditingLayout grootStickerEditingLayout2 = this.LIZ;
                VideoPublishEditModel videoPublishEditModel = grootStickerEditingLayout2.v;
                if (videoPublishEditModel != null && videoPublishEditModel.getHasRecordGrootData()) {
                    CreativeMonitorExperiment.LJII("slide_species_card", new ALambdaS902S0100000_18(grootStickerEditingLayout2, 103));
                }
            }
        };
        Button button = this.o;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfirmButton");
            button = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS40S0100000_2(this, 3917));
        FrameLayout frameLayout = this.s;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTouchOutside");
            frameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(this, 3918));
        CheckBox checkBox = this.q;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSpecificButton");
            checkBox = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(checkBox, new ACListenerS40S0100000_2(this, 3919));
        RelativeLayout relativeLayout2 = this.p;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBottomPanelLayout");
        } else {
            relativeLayout = relativeLayout2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, new View.OnClickListener() { // from class: X.04jt
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1224204jt.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1224204jt viewOnClickListenerC1224204jt, View view) {
                String simpleName;
                viewOnClickListenerC1224204jt.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1224204jt.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.so.gro1.GrootStickerEditingLayout$initLocalListener$5", "com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_social_groot_GrootStickerEditingLayout$initLocalListener$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        setVisibility(4);
    }
}
