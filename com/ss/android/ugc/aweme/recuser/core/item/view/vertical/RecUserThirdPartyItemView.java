package com.ss.android.ugc.aweme.recuser.core.item.view.vertical;

import X.C0XNL;
import X.C100K;
import X.C104P;
import X.C105M;
import X.C105O;
import X.C192285104i;
import X.C19323110by;
import X.C564520LyJ;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView;
import com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes33.dex */
public class RecUserThirdPartyItemView<Item extends C105M> extends AbsRecUserItemView<Item> {
    public final C105O e;
    public final RelationItemViewMobParams f;
    public String g;
    public Item h;
    public final C19323110by i;
    public final SmartImageView j;
    public final DmtTextView k;
    public final DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final FollowUserButton f11950m;
    public final AppCompatImageView n;
    public final View o;
    public final ViewGroup p;

    public final C105O getConfig() {
        return this.e;
    }

    public final Item getData() {
        return this.h;
    }

    public final String getEnterFrom() {
        return this.g;
    }

    public final RelationItemViewMobParams getMobParams() {
        return this.f;
    }

    public final RecUserViewModel getRecUserViewModel() {
        return (RecUserViewModel) this.i.getValue();
    }

    public final int getLayoutResource() {
        Integer numValueOf = Integer.valueOf(this.e.LIZLLL);
        if (numValueOf.intValue() != 0) {
            return numValueOf.intValue();
        }
        return R.layout.__res_0x7f0d2cb5;
    }

    public void LIZLLL() {
        String str;
        Item item = this.h;
        String str2 = null;
        if (item != null && (str = item.g) != null && str.length() != 0) {
            Context context = getContext();
            Item item2 = this.h;
            if (item2 != null) {
                str2 = item2.g;
            }
            SmartRouter.buildRoute(context, str2).open();
        }
    }

    public final String getShownId() {
        String strId;
        StringBuilder sb = StringBuilderCache.get();
        Item item = this.h;
        if (item != null) {
            strId = item.id();
        } else {
            strId = null;
        }
        sb.append(strId);
        sb.append('@');
        sb.append(this.g);
        sb.append('@');
        sb.append(getContext().hashCode());
        return StringBuilderCache.release(sb);
    }

    public final void setData(Item item) {
        this.h = item;
    }

    public final void setEnterFrom(String str) {
        this.g = str;
    }

    public final void setDividerVisible(boolean z) {
        View view = this.o;
        if (view != null) {
            ViewExtentionKt.LIZIZ(view, z);
        }
    }

    public void LJ(Item data) {
        Intrinsics.checkNotNullParameter(data, "data");
        getRecUserViewModel().fl1(data);
    }

    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.it.v.ver5.RecUserThirdPartyItemView", "com_ss_android_ugc_aweme_recuser_core_item_view_vertical_RecUserThirdPartyItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView
    public final void LIZ(C100K c100k) throws Resources.NotFoundException {
        GenericDraweeHierarchy hierarchy;
        String string;
        CharSequence text;
        CharSequence text2;
        GenericDraweeHierarchy hierarchy2;
        GenericDraweeHierarchy hierarchy3;
        Item data = (Item) c100k;
        Intrinsics.checkNotNullParameter(data, "data");
        this.h = data;
        int i = this.e.LIZIZ;
        if (i != 1) {
            if (i != 2) {
                SmartImageView smartImageView = this.j;
                if (smartImageView != null) {
                    smartImageView.setBackgroundResource(R.drawable.__res_0x7f082146);
                }
                SmartImageView smartImageView2 = this.j;
                if (smartImageView2 != null && (hierarchy3 = smartImageView2.getHierarchy()) != null) {
                    hierarchy3.setPlaceholderImage(data.b, ScalingUtils.ScaleType.CENTER_CROP);
                }
            } else {
                SmartImageView smartImageView3 = this.j;
                if (smartImageView3 != null) {
                    smartImageView3.setBackgroundResource(R.drawable.__res_0x7f082147);
                }
                SmartImageView smartImageView4 = this.j;
                if (smartImageView4 != null && (hierarchy2 = smartImageView4.getHierarchy()) != null) {
                    hierarchy2.setPlaceholderImage(data.d, ScalingUtils.ScaleType.CENTER_CROP);
                }
            }
        } else {
            SmartImageView smartImageView5 = this.j;
            if (smartImageView5 != null) {
                smartImageView5.setBackgroundResource(R.drawable.__res_0x7f082148);
            }
            SmartImageView smartImageView6 = this.j;
            if (smartImageView6 != null && (hierarchy = smartImageView6.getHierarchy()) != null) {
                hierarchy.setPlaceholderImage(data.c, ScalingUtils.ScaleType.CENTER_CROP);
            }
        }
        DmtTextView dmtTextView = this.k;
        if (dmtTextView != null) {
            dmtTextView.setText(data.e);
        }
        DmtTextView dmtTextView2 = this.l;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(data.f);
        }
        StringBuilder sb = StringBuilderCache.get();
        DmtTextView dmtTextView3 = this.k;
        String string2 = null;
        if (dmtTextView3 != null && (text2 = dmtTextView3.getText()) != null) {
            string = text2.toString();
        } else {
            string = null;
        }
        sb.append(string);
        DmtTextView dmtTextView4 = this.l;
        if (dmtTextView4 != null && (text = dmtTextView4.getText()) != null) {
            string2 = text.toString();
        }
        sb.append(string2);
        setContentDescription(StringBuilderCache.release(sb));
        FollowUserButton followUserButton = this.f11950m;
        if (followUserButton != null) {
            String string3 = followUserButton.getContext().getString(R.string.__res_0x7f111975);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            followUserButton.setContentDescription(followUserButton.getContext().getString(R.string.__res_0x7f1133e8, string3));
            followUserButton.setUnFollowedText(string3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(followUserButton, new ACListenerS40S0100000_2(this, 3626));
        }
        AppCompatImageView appCompatImageView = this.n;
        if (appCompatImageView != null) {
            String string4 = appCompatImageView.getContext().getResources().getString(R.string.__res_0x7f1175e4);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            appCompatImageView.setContentDescription(appCompatImageView.getContext().getString(R.string.__res_0x7f1133e8, string4));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS16S0200000_2(this, data, 921));
        }
        if (this.e.LJIIIIZZ) {
            View view = this.o;
            if (view != null) {
                ViewExtensionFunctionsKt.setMargin(view, 0, -1, -1, -1);
            }
            View view2 = this.o;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecUserThirdPartyItemView(C192285104i recUserContext) {
        super(recUserContext);
        Intrinsics.checkNotNullParameter(recUserContext, "recUserContext");
        C104P c104p = recUserContext.b;
        C105O c105o = c104p.LJ.LIZLLL;
        this.e = c105o;
        RelationItemViewMobParams relationItemViewMobParams = c104p.LIZLLL;
        this.f = relationItemViewMobParams;
        this.g = relationItemViewMobParams.LIZ;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(RecUserViewModel.class);
        this.i = new C19323110by(orCreateKotlinClass, new ALambdaS869S0100000_38(orCreateKotlinClass, 684), new ALambdaS869S0100000_38(recUserContext, 685), new ALambdaS869S0100000_38(recUserContext, 686), null);
        LayoutInflater.from(getContext()).inflate(getLayoutResource(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -2));
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_avatar);
        this.j = smartImageView;
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vz6);
        this.k = dmtTextView;
        DmtTextView dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fw7);
        this.l = dmtTextView2;
        FollowUserButton followUserButton = (FollowUserButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dhd);
        this.f11950m = followUserButton;
        AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.close);
        this.n = appCompatImageView;
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.divider);
        this.p = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mvt);
        setClickable(true);
        if (smartImageView != null) {
            smartImageView.setBackground(null);
        }
        if (followUserButton != null) {
            followUserButton.setTheme(c105o.LIZIZ);
        }
        C564520LyJ.LIZ(followUserButton);
        if (c105o.LIZIZ != 1) {
            TypedValue typedValue = new TypedValue();
            getContext().getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true);
            setBackgroundResource(typedValue.resourceId);
        } else {
            setBackgroundResource(R.drawable.__res_0x7f080ce5);
        }
        int i = c105o.LIZIZ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (appCompatImageView != null) {
                        appCompatImageView.setVisibility(8);
                    }
                } else {
                    if (smartImageView != null) {
                        smartImageView.setBackgroundResource(R.drawable.__res_0x7f082147);
                    }
                    if (dmtTextView != null) {
                        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060095));
                    }
                    if (dmtTextView2 != null) {
                        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060095));
                    }
                    if (appCompatImageView != null) {
                        Drawable drawable = ContextCompat.getDrawable(appCompatImageView.getContext(), R.drawable.__res_0x7f082ecd);
                        if (drawable != null) {
                            DrawableCompat.wrap(drawable);
                            Drawable drawableMutate = drawable.mutate();
                            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(appCompatImageView.getContext(), R.color.ConstTextInverse));
                            appCompatImageView.setImageDrawable(drawableMutate);
                        }
                        appCompatImageView.setVisibility(8);
                    }
                }
            } else {
                if (smartImageView != null) {
                    smartImageView.setBackgroundResource(R.drawable.__res_0x7f082148);
                }
                if (dmtTextView != null) {
                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse));
                }
                if (dmtTextView2 != null) {
                    dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse3));
                }
                if (appCompatImageView != null) {
                    Drawable drawable2 = ContextCompat.getDrawable(appCompatImageView.getContext(), R.drawable.__res_0x7f082ecd);
                    if (drawable2 != null) {
                        DrawableCompat.wrap(drawable2);
                        Drawable drawableMutate2 = drawable2.mutate();
                        Intrinsics.checkNotNullExpressionValue(drawableMutate2, "mutate(...)");
                        DrawableCompat.setTint(drawableMutate2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(appCompatImageView.getContext(), R.color.__res_0x7f061b49));
                        appCompatImageView.setImageDrawable(drawableMutate2);
                    }
                    appCompatImageView.setVisibility(8);
                }
            }
        } else {
            if (smartImageView != null) {
                smartImageView.setBackgroundResource(R.drawable.__res_0x7f082146);
            }
            if (appCompatImageView != null) {
                Drawable drawable3 = ContextCompat.getDrawable(appCompatImageView.getContext(), R.drawable.__res_0x7f082ecd);
                if (drawable3 != null) {
                    DrawableCompat.wrap(drawable3);
                    Drawable drawableMutate3 = drawable3.mutate();
                    Intrinsics.checkNotNullExpressionValue(drawableMutate3, "mutate(...)");
                    DrawableCompat.setTint(drawableMutate3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(appCompatImageView.getContext(), R.color.TextPrimary));
                    appCompatImageView.setImageDrawable(drawableMutate3);
                }
                appCompatImageView.setVisibility(8);
            }
        }
        if (c105o.LIZJ && appCompatImageView != null) {
            appCompatImageView.setVisibility(0);
        }
        int i2 = c105o.LJI;
        if (i2 > 0 && followUserButton != null) {
            followUserButton.setUnFollowBgResId(i2);
        }
        int i3 = c105o.LJFF;
        if (i3 > 0 && followUserButton != null) {
            followUserButton.setTextSize(i3);
        }
        if (smartImageView != null) {
            if (c105o.LJ > 0) {
                smartImageView.getLayoutParams().width = c105o.LJ;
                smartImageView.getLayoutParams().height = c105o.LJ;
                smartImageView.requestLayout();
            }
            int i4 = smartImageView.getLayoutParams().width / 5;
            smartImageView.setPadding(i4, i4, i4, i4);
        }
        if (followUserButton != null) {
            ViewExtensionFunctionsKt.updateLayoutSize(c105o.LJII, -1, followUserButton);
        }
        ViewExtensionFunctionsKt.onDebounceClick(500L, this, new ALambdaS922S0100000_38((RecUserThirdPartyItemView) this, 823));
    }
}
