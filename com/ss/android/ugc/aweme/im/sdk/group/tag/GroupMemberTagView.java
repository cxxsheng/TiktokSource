package com.ss.android.ugc.aweme.im.sdk.group.tag;

import X.C0XNL;
import X.C1712550uYc;
import X.C1712580uYf;
import X.C1712590uYg;
import X.C555440Ljf;
import Y.ACListenerS46S0200000_34;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bd.im.model.group.tag.TagDisplayStyle;
import com.bd.im.model.group.tag.TagImage;
import com.bd.im.model.group.tag.TagStyleType;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupMemberTagView extends LinearLayout {
    public static final C1712590uYg d = new C1712590uYg(10.0f, UExKt.LIZIZ(15), (int) UExKt.LIZ(0.5f), UExKt.LIZIZ(4), UExKt.LIZIZ(3), UExKt.LIZIZ(11));
    public static final C1712590uYg e = new C1712590uYg(12.0f, UExKt.LIZIZ(18), (int) UExKt.LIZ(1.5f), UExKt.LIZIZ(5), UExKt.LIZIZ(4), UExKt.LIZIZ(14));
    public static final C1712590uYg f = new C1712590uYg(10.0f, UExKt.LIZIZ(16), (int) UExKt.LIZ(1.0f), UExKt.LIZIZ(4), UExKt.LIZIZ(3), UExKt.LIZIZ(11));
    public static final C1712590uYg g;
    public static final C1712590uYg h;
    public final RemoteImageView a;
    public final DuxTextView b;
    public C1712550uYc c;

    static {
        UExKt.LIZIZ(24);
        UExKt.LIZ(1.0f);
        UExKt.LIZIZ(5);
        UExKt.LIZ(4.5f);
        UExKt.LIZIZ(14);
        g = new C1712590uYg(10.0f, UExKt.LIZIZ(16), (int) UExKt.LIZ(1.0f), UExKt.LIZIZ(3), UExKt.LIZIZ(3), UExKt.LIZIZ(11));
        h = new C1712590uYg(12.0f, UExKt.LIZIZ(18), (int) UExKt.LIZ(1.5f), UExKt.LIZIZ(5), UExKt.LIZIZ(3), UExKt.LIZIZ(14));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.gr.tag.GroupMemberTagView", "com_ss_android_ugc_aweme_im_sdk_group_tag_GroupMemberTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(C1712550uYc params) {
        Integer width;
        Integer height;
        Integer width2;
        Integer height2;
        Intrinsics.checkNotNullParameter(params, "params");
        this.c = params;
        TagDisplayStyle tagDisplayStyle = params.LIZ.getTagDisplayStyle();
        if (tagDisplayStyle == null) {
            IMLog2.LIZJ(IMModuleTag.GROUP_MEMBER_TAG, "bind, tagStyle is null");
            setVisibility(8);
            return;
        }
        setVisibility(0);
        Integer type = tagDisplayStyle.getType();
        int type2 = TagStyleType.ICON.getType();
        if (type != null && type.intValue() == type2) {
            TagDisplayStyle tagDisplayStyle2 = params.LIZ.getTagDisplayStyle();
            if (tagDisplayStyle2 == null) {
                IMLog2.LIZJ(IMModuleTag.GROUP_MEMBER_TAG, "bindIcon, tagStyle is null");
            } else {
                C1712590uYg c1712590uYg = params.LIZIZ;
                setPadding(0, 0, 0, 0);
                setBackgroundColor(0);
                this.a.setVisibility(0);
                int iIntValue = c1712590uYg.LIZ;
                try {
                    TagImage icon = tagDisplayStyle2.getIcon();
                    if (icon != null) {
                        width2 = icon.getWidth();
                    } else {
                        width2 = null;
                    }
                    TagImage icon2 = tagDisplayStyle2.getIcon();
                    if (icon2 != null) {
                        height2 = icon2.getHeight();
                    } else {
                        height2 = null;
                    }
                    if (width2 != null && height2 != null && width2.intValue() > 0 && height2.intValue() > 0) {
                        iIntValue = (int) (((width2.intValue() * 1.0f) / height2.intValue()) * c1712590uYg.LIZ);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.gr.tag.GroupMemberTagView", "bindIcon", "java/lang/Exception", ProfileManager.VERSION);
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER_TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bindIcon, e = ");
                    sb.append(e2.getMessage());
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    iIntValue = c1712590uYg.LIZ;
                }
                ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                layoutParams.width = iIntValue;
                layoutParams.height = c1712590uYg.LIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, layoutParams);
                C555440Ljf c555440Ljf = new C555440Ljf(this.a);
                c555440Ljf.LIZ("GroupMemberTagView-icon");
                String strLIZ = C1712580uYf.LIZ(tagDisplayStyle2.getIcon());
                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                frescoLoadParams.LIZLLL = strLIZ;
                ImFrescoHelper.loadFresco(frescoLoadParams);
                this.b.setVisibility(8);
            }
        } else {
            int type3 = TagStyleType.TEXT.getType();
            if (type != null && type.intValue() == type3) {
                TagDisplayStyle tagDisplayStyle3 = params.LIZ.getTagDisplayStyle();
                if (tagDisplayStyle3 == null) {
                    IMLog2.LIZJ(IMModuleTag.GROUP_MEMBER_TAG, "bindText, tagStyle is null");
                } else {
                    C1712590uYg c1712590uYg2 = params.LIZIZ;
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(C1712580uYf.LIZIZ(tagDisplayStyle3));
                    gradientDrawable.setCornerRadius(c1712590uYg2.LJ);
                    setBackground(gradientDrawable);
                    int i = c1712590uYg2.LIZLLL;
                    int i2 = c1712590uYg2.LIZJ;
                    setPadding(i, i2, i, i2);
                    this.a.setVisibility(8);
                    this.b.setVisibility(0);
                    this.b.setText(tagDisplayStyle3.getText());
                    this.b.setTextSize(1, c1712590uYg2.LIZIZ);
                    this.b.setTextColor(C1712580uYf.LIZJ(tagDisplayStyle3));
                    IMViewExtKt.LIZJ(this.b, 0);
                }
            } else {
                int type4 = TagStyleType.ICON_TEXT.getType();
                if (type != null && type.intValue() == type4) {
                    TagDisplayStyle tagDisplayStyle4 = params.LIZ.getTagDisplayStyle();
                    if (tagDisplayStyle4 == null) {
                        IMLog2.LIZJ(IMModuleTag.GROUP_MEMBER_TAG, "bindIconText, tagStyle is null");
                    } else {
                        C1712590uYg c1712590uYg3 = params.LIZIZ;
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setColor(C1712580uYf.LIZIZ(tagDisplayStyle4));
                        gradientDrawable2.setCornerRadius(c1712590uYg3.LJ);
                        setBackground(gradientDrawable2);
                        int i3 = c1712590uYg3.LIZLLL;
                        int i4 = c1712590uYg3.LIZJ;
                        setPadding(i3, i4, i3, i4);
                        this.a.setVisibility(0);
                        int iIntValue2 = c1712590uYg3.LJFF;
                        try {
                            TagImage icon3 = tagDisplayStyle4.getIcon();
                            if (icon3 != null) {
                                width = icon3.getWidth();
                            } else {
                                width = null;
                            }
                            TagImage icon4 = tagDisplayStyle4.getIcon();
                            if (icon4 != null) {
                                height = icon4.getHeight();
                            } else {
                                height = null;
                            }
                            if (width != null && height != null && width.intValue() > 0 && height.intValue() > 0) {
                                iIntValue2 = (int) (((width.intValue() * 1.0f) / height.intValue()) * c1712590uYg3.LIZ);
                            }
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.sd.gr.tag.GroupMemberTagView", "bindIconText", "java/lang/Exception", ProfileManager.VERSION);
                            IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_MEMBER_TAG;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("bindIconText, e = ");
                            sb2.append(e3.getMessage());
                            IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
                            iIntValue2 = c1712590uYg3.LJFF;
                        }
                        ViewGroup.LayoutParams layoutParams2 = this.a.getLayoutParams();
                        layoutParams2.width = iIntValue2;
                        layoutParams2.height = c1712590uYg3.LJFF;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, layoutParams2);
                        C555440Ljf c555440Ljf2 = new C555440Ljf(this.a);
                        c555440Ljf2.LIZ("GroupMemberTagView-bindIconText");
                        String strLIZ2 = C1712580uYf.LIZ(tagDisplayStyle4.getIcon());
                        FrescoLoadParams frescoLoadParams2 = c555440Ljf2.LIZ;
                        frescoLoadParams2.LIZLLL = strLIZ2;
                        ImFrescoHelper.loadFresco(frescoLoadParams2);
                        this.b.setVisibility(0);
                        this.b.setText(tagDisplayStyle4.getText());
                        this.b.setTextSize(1, c1712590uYg3.LIZIZ);
                        this.b.setTextColor(C1712580uYf.LIZJ(tagDisplayStyle4));
                        IMViewExtKt.LIZJ(this.b, UExKt.LIZIZ(2));
                    }
                } else {
                    setVisibility(8);
                }
            }
        }
        if (params.LIZJ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS46S0200000_34(this, params, 15));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberTagView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayout.inflate(context, R.layout.__res_0x7f0d18a9, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.text);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
