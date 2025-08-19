package com.ss.android.ugc.aweme.interaction.barrage.widget;

import X.C0XNL;
import X.C10W6;
import X.C1348230l50;
import X.C1384110m0s;
import X.C1389500m9Z;
import X.C1389510m9a;
import X.C1389520m9b;
import X.C19391710n2;
import X.C19452010wl;
import X.C21629519e6;
import X.C2255411D9k;
import X.C2255481D9r;
import X.C777270UUg;
import X.InterfaceC1383690m0C;
import X.ViewOnAttachStateChangeListenerC1384120m0t;
import Y.ACListenerS54S0100000_17;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLabelModel;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.quick.helper.DescCommonHelper;
import com.ss.android.ugc.aweme.feed.widget.MarqueeView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import com.ss.android.ugc.aweme.interaction.barrage.BaseBarrageItemView;
import com.ss.android.ugc.aweme.interaction.barrage.exps.FamiliarStory24BarrageBrandname;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.service.PermissionUsageScene;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.spi.PermissionUsageSceneDataImpl;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes24.dex */
public class VideoDescBarrageItemView extends BaseBarrageItemView<C1384110m0s> {
    public final BarrageTagLayout A;
    public final DuxTextView B;
    public User C;
    public CharSequence D;
    public CharSequence E;
    public SpannableStringBuilder F;
    public int G;
    public C1384110m0s H;
    public String I;
    public final View q;
    public final AvatarImageView r;
    public final View s;

    /* renamed from: t, reason: collision with root package name */
    public final View f10931t;
    public final DmtTextView u;
    public final DmtTextView v;
    public final DmtTextView w;
    public final DmtTextView x;
    public final ImageView y;
    public final VideoMusicTitleLayout z;

    @Override // com.ss.android.ugc.aweme.interaction.barrage.BaseBarrageItemView
    public int getContentResId() {
        return R.layout.__res_0x7f0d1082;
    }

    @Override // com.ss.android.ugc.aweme.interaction.barrage.BaseBarrageItemView
    public final void LJII() {
        super.LJII();
        View mRootView = this.q;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        LJI(mRootView);
        LJFF(this.s);
    }

    @Override // com.ss.android.ugc.aweme.interaction.barrage.BaseBarrageItemView
    public int getMaxTextWidth() {
        return super.getMaxTextWidth() - ((int) UIUtils.dip2Px(getContext(), 24.0f));
    }

    @Override // com.ss.android.ugc.aweme.interaction.barrage.BaseBarrageItemView
    public final void LIZLLL() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = this.q;
        if (view != null) {
            view.setBackground(getContext().getDrawable(R.drawable.__res_0x7f085f4e));
        }
        this.s.setBackground(getContext().getDrawable(R.drawable.__res_0x7f081cf7));
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 16.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 4.0f);
        ViewGroup.LayoutParams layoutParams = this.f10931t.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMarginStart(iDip2Px);
            marginLayoutParams.rightMargin = iDip2Px;
            marginLayoutParams.setMarginEnd(iDip2Px);
            marginLayoutParams.leftMargin = iDip2Px;
            marginLayoutParams.topMargin = iDip2Px2;
            marginLayoutParams.bottomMargin = iDip2Px2;
        }
    }

    @Override // com.ss.android.ugc.aweme.interaction.barrage.BaseBarrageItemView
    public final void LIZ() {
        C19452010wl c19452010wl = C19452010wl.LIZIZ;
        InterfaceC1383690m0C interfaceC1383690m0CLIZIZ = c19452010wl.LIZIZ();
        AvatarImageView avatarImageView = this.r;
        LargeFontRule largeFontRule = LargeFontRule.MAX_130;
        interfaceC1383690m0CLIZIZ.LIZLLL(avatarImageView, 40, 40, largeFontRule);
        c19452010wl.LIZIZ().LIZIZ(this.u, 13, largeFontRule);
        c19452010wl.LIZIZ().LIZIZ(this.B, 13, largeFontRule);
        c19452010wl.LIZIZ().LIZIZ(this.v, 13, largeFontRule);
        c19452010wl.LIZIZ().LIZIZ(this.w, 14, largeFontRule);
        c19452010wl.LIZIZ().LIZIZ(this.x, 14, largeFontRule);
        c19452010wl.LIZIZ().LIZIZ(this.x, 14, largeFontRule);
        BarrageTagLayout barrageTagLayout = this.A;
        barrageTagLayout.getClass();
        c19452010wl.LIZIZ().LIZLLL(barrageTagLayout.LIZLLL(R.id.zyg), 15, 15, largeFontRule);
        c19452010wl.LIZIZ().LIZIZ(barrageTagLayout.LIZLLL(R.id.zxs), 14, largeFontRule);
        c19452010wl.LIZIZ().LIZLLL(this.y, 29, 29, largeFontRule);
    }

    public /* synthetic */ VideoDescBarrageItemView(Context context) {
        this(context, null, 0);
    }

    @Override // com.ss.android.ugc.aweme.interaction.barrage.BaseBarrageItemView
    public final void LJIIIZ(boolean z) {
        super.LJIIIZ(z);
        VideoMusicTitleLayout videoMusicTitleLayout = this.z;
        if (!videoMusicTitleLayout.o) {
            videoMusicTitleLayout.o = true;
            MarqueeView marqueeView = videoMusicTitleLayout.n;
            if (marqueeView != null) {
                marqueeView.LIZIZ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.interaction.barrage.BaseBarrageItemView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.w.vid206", "com_ss_android_ugc_aweme_interaction_barrage_widget_VideoDescBarrageItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setUpDescText(Aweme aweme) {
        String str;
        SpannableStringBuilder spannableStringBuilder = this.F;
        if (spannableStringBuilder != null) {
            CharSequence charSequence = this.D;
            if (charSequence != null) {
                spannableStringBuilder.append(charSequence);
            }
            this.D = spannableStringBuilder;
            this.w.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        } else {
            this.w.setText(this.D);
        }
        EmojiViewHelper.checkEmoji(this.w);
        if (!TextUtils.isEmpty(this.E)) {
            this.x.setVisibility(0);
            this.x.setText(this.E);
            EmojiViewHelper.checkEmoji(this.x);
        }
        List<TextExtraStruct> textExtra = aweme.getTextExtra();
        if (textExtra != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : textExtra) {
                TextExtraStruct textExtraStruct = (TextExtraStruct) obj;
                if (textExtraStruct.getType() == 12 && (str = textExtraStruct.sentenceId) != null && str.length() > 0) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TextExtraStruct extra = (TextExtraStruct) it.next();
                Intrinsics.checkNotNull(extra);
                Intrinsics.checkNotNullParameter(extra, "extra");
                int length = this.w.getText().length();
                int start = extra.getStart();
                if (start >= 0 && start < length) {
                    LJIJI(this.w, extra.getStart(), extra);
                    return;
                }
                int length2 = this.w.getText().length() + this.x.getText().length();
                int start2 = extra.getStart();
                if (start2 >= 0 && start2 < length2) {
                    LJIJI(this.x, extra.getStart() - this.w.getText().length(), extra);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(com.ss.android.ugc.aweme.feed.model.Aweme r16) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.barrage.widget.VideoDescBarrageItemView.LJIILLIIL(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public final String LJIILIIL(Aweme aweme) throws Resources.NotFoundException {
        AwemeStatus status;
        Integer numValueOf;
        String strLIZ;
        String string = "";
        if (C21629519e6.LJJJJLL(aweme) && ((status = aweme.getStatus()) == null || !status.isProhibited())) {
            String strLIZ2 = null;
            C1389500m9Z c1389500m9Z = (C1389500m9Z) PermissionUsageSceneDataImpl.LIZLLL().LIZJ(new C1348230l50(aweme, "video_barrage"), null, C1389500m9Z.class);
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            String textForScene = privacyPermissionService.LJIILJJIL().getTextForScene(PermissionUsageScene.BARRAGE, new C777270UUg(aweme, null), null);
            C1389520m9b barrageConfig = C2255481D9r.LIZIZ.getBarrageConfig(C2255411D9k.LIZ(aweme));
            if (barrageConfig != null) {
                strLIZ2 = C1389510m9a.LIZ(barrageConfig, aweme, AccountProxyService.userService().getCurUser().isSecret());
            }
            if (c1389500m9Z != null) {
                String strLIZIZ = c1389500m9Z.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                if (AccountProxyService.userService().getCurUser().isSecret() && (strLIZ = c1389500m9Z.LIZ()) != null) {
                    strLIZIZ = strLIZ;
                }
                if (strLIZIZ.length() != 0) {
                    string = getMContext().getResources().getString(R.string.__res_0x7f112cd6, strLIZIZ);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
            } else if (privacyPermissionService.LJJJJI(aweme) && strLIZ2 != null) {
                if (strLIZ2.length() != 0) {
                    string = getMContext().getResources().getString(R.string.__res_0x7f112cd6, strLIZ2);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
            } else if (LoaderUtil.INSTANCE.isNotNullOrEmpty(textForScene)) {
                string = getMContext().getResources().getString(R.string.__res_0x7f112cd6, textForScene);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else if (privacyPermissionService.LJJL(aweme)) {
                string = getMContext().getResources().getString(R.string.__res_0x7f112cd6, getContext().getResources().getString(R.string.__res_0x7f11b744));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else if (privacyPermissionService.LJII(aweme)) {
                string = getMContext().getResources().getString(R.string.__res_0x7f112cd6, getContext().getResources().getString(R.string.__res_0x7f116633));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else if (privacyPermissionService.LJJIJIL(aweme)) {
                string = getMContext().getResources().getString(R.string.__res_0x7f112cd6, getContext().getResources().getString(R.string.__res_0x7f112d8b));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else if (privacyPermissionService.LJJIJIIJIL(aweme)) {
                string = getMContext().getResources().getString(R.string.__res_0x7f112cd6, getContext().getResources().getString(R.string.__res_0x7f112e20));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else if (privacyPermissionService.LJIJI(aweme)) {
                string = getMContext().getResources().getString(R.string.__res_0x7f112cd6, getContext().getResources().getString(R.string.__res_0x7f11b744));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else if (privacyPermissionService.LJIIJJI(aweme)) {
                string = getMContext().getResources().getString(R.string.__res_0x7f112cd6, privacyPermissionService.LJIILJJIL().getBarrageMutualFriendsText());
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else if (privacyPermissionService.LJJJJLI(aweme)) {
                string = getMContext().getResources().getString(R.string.__res_0x7f112cd6, getContext().getResources().getString(R.string.__res_0x7f11b744));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else {
                List<AwemeLabelModel> list = aweme.videoLabels;
                if (list != null) {
                    char c = 65535;
                    for (AwemeLabelModel awemeLabelModel : list) {
                        if (awemeLabelModel != null && (numValueOf = Integer.valueOf(awemeLabelModel.getLabelType())) != null) {
                            if (numValueOf.intValue() == 1) {
                                if (c > 1) {
                                    string = getMContext().getResources().getString(R.string.__res_0x7f112cd6, getContext().getResources().getString(R.string.__res_0x7f116c9e));
                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                    c = 1;
                                }
                            } else if (numValueOf.intValue() == 11) {
                                if (c > 11) {
                                    string = getMContext().getResources().getString(R.string.__res_0x7f112cd6, PrivacyPermissionService.LIZIZ.LJIILJJIL().getBarrageMutualFriendsText());
                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                    c = 11;
                                }
                            } else if (numValueOf.intValue() == 14 && c > 14) {
                                string = getMContext().getResources().getString(R.string.__res_0x7f112cd6, getContext().getResources().getString(R.string.__res_0x7f11b744));
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                c = 14;
                            }
                        }
                    }
                }
            }
            if (TextUtils.isEmpty(string) && PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                string = getMContext().getResources().getString(R.string.__res_0x7f112cd6, getContext().getResources().getString(R.string.__res_0x7f116c9e));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            if (TextUtils.isEmpty(string) && PrivacyPermissionService.LIZIZ.LJFF(aweme) && AccountProxyService.userService().getCurUser().isSecret() && C21629519e6.LJIJI(aweme)) {
                String string2 = getMContext().getResources().getString(R.string.__res_0x7f112cd6, getContext().getResources().getString(R.string.__res_0x7f112f1a));
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            }
        }
        return string;
    }

    public void LJIIJ(StringBuilder builder, Aweme aweme) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        User author = aweme.getAuthor();
        if (author == null) {
            return;
        }
        if (C10W6.LJIIJ(author)) {
            this.v.setVisibility(0);
            builder.append(getMContext().getResources().getText(R.string.__res_0x7f11334c));
        } else {
            if (!C10W6.LJIILIIL(author) && !C10W6.LJJ(author.getUid())) {
                this.v.setVisibility(0);
                String strLJJIIJ = C19391710n2.LIZIZ.LJJIIJ(author);
                if (!StringsKt__StringsKt.isBlank(strLJJIIJ)) {
                    builder.append(strLJJIIJ);
                    return;
                } else {
                    builder.append(getMContext().getResources().getText(R.string.__res_0x7f110ea0));
                    return;
                }
            }
            this.v.setVisibility(8);
        }
    }

    public final void LJIIZILJ(Aweme aweme, CenterImageSpan centerImageSpan) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("story");
        if (TextUtils.isEmpty(aweme.getDesc())) {
            spannableStringBuilder.append((CharSequence) getMContext().getResources().getString(R.string.__res_0x7f112deb, BrandService.INSTANCE.getString((String) FamiliarStory24BarrageBrandname.LIZ.getValue())));
            spannableStringBuilder.setSpan(centerImageSpan, 0, 5, 17);
            spannableStringBuilder.append((CharSequence) LJIILIIL(aweme));
            this.D = spannableStringBuilder;
            this.w.setMaxLines(2);
            return;
        }
        spannableStringBuilder.append((CharSequence) aweme.getDesc());
        LJIIJJI(aweme, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(this.D);
        spannableStringBuilder2.setSpan(centerImageSpan, 0, 5, 17);
        this.D = spannableStringBuilder2;
    }

    public final void LJIILL(String str, List list) {
        String str2;
        String string;
        if (list.size() <= 1) {
            return;
        }
        TextPaint paint = this.w.getPaint();
        int maxTextWidth = getMaxTextWidth();
        StringBuilder sb = new StringBuilder();
        String str3 = (String) list.get(0);
        float fMeasureText = paint.measureText(str3);
        if (this.F != null) {
            fMeasureText += this.G;
        }
        if (fMeasureText > maxTextWidth) {
            int iLJIILJJIL = LJIILJJIL(0, str, str3);
            this.D = str3.subSequence(0, iLJIILJJIL).toString();
            sb.append(str3.subSequence(iLJIILJJIL, LJIILJJIL(1, str, str3.subSequence(iLJIILJJIL, str3.length())) + iLJIILJJIL));
            boolean zIsEmpty = TextUtils.isEmpty(str);
            sb.append("…");
            if (zIsEmpty) {
                str2 = "toString(...)";
                string = sb.toString();
            } else {
                sb.append(str);
                str2 = "append(...)";
                string = sb;
            }
            Intrinsics.checkNotNullExpressionValue(string, str2);
            this.E = string;
            return;
        }
        this.D = str3;
        String str4 = (String) list.get(1);
        StringsKt.clear(sb);
        String strSubstring = str4.substring(0, Math.min(str4.length(), 3));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        if (list.size() >= 3 || str4.length() > 3) {
            sb.append("…");
        }
        if (str.length() > 0) {
            sb.append(str);
        }
        this.E = sb.toString();
    }

    public final void LJIIJJI(Aweme aweme, CharSequence charSequence) throws Resources.NotFoundException {
        List listSplit$default;
        String str;
        int size;
        String str2;
        int maxTextWidth = getMaxTextWidth();
        TextPaint paint = this.w.getPaint();
        String strLJIILIIL = LJIILIIL(aweme);
        StringBuilder sb = new StringBuilder();
        DescCommonHelper.LIZ.getClass();
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        sb.append(charSequence);
        sb.append(strLJIILIIL);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        float fMeasureText = paint.measureText(string);
        if (this.F != null) {
            fMeasureText += this.G;
        }
        StringsKt.clear(sb);
        try {
            listSplit$default = StringsKt__StringsKt.split$default(charSequence, new char[]{'\n'}, false, 0, 6, (Object) null);
        } catch (Throwable th) {
            th = th;
        }
        if (listSplit$default.size() > 1) {
            LJIILL(strLJIILIIL, listSplit$default);
            return;
        }
        if (fMeasureText > maxTextWidth * 2) {
            int iLJIILJJIL = LJIILJJIL(0, strLJIILIIL, charSequence);
            List<TextExtraStruct> textExtra = aweme.getTextExtra();
            if (textExtra != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : textExtra) {
                    TextExtraStruct textExtraStruct = (TextExtraStruct) obj;
                    if (textExtraStruct.getType() == 12 && textExtraStruct.getStart() <= iLJIILJJIL) {
                        arrayList.add(obj);
                    }
                }
                size = arrayList.size();
            } else {
                size = 0;
            }
            this.D = charSequence.subSequence(0, Math.max(0, iLJIILJJIL - size)).toString();
            sb.append(charSequence.subSequence(iLJIILJJIL, LJIILJJIL(1, strLJIILIIL, charSequence.subSequence(iLJIILJJIL, charSequence.length())) + iLJIILJJIL));
            if (TextUtils.isEmpty(strLJIILIIL)) {
                sb.append("…");
                String string2 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                str2 = string2;
            } else {
                sb.append("…");
                sb.append(strLJIILIIL);
                str2 = sb;
            }
            this.E = str2;
            return;
        }
        int size2 = 0;
        if (fMeasureText > maxTextWidth) {
            sb.append(charSequence);
            sb.append(strLJIILIIL);
            String string3 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            try {
                int iLJIILJJIL2 = LJIILJJIL(0, strLJIILIIL, charSequence);
                List<TextExtraStruct> textExtra2 = aweme.getTextExtra();
                if (textExtra2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : textExtra2) {
                        TextExtraStruct textExtraStruct2 = (TextExtraStruct) obj2;
                        if (textExtraStruct2.getType() == 12 && textExtraStruct2.getStart() <= iLJIILJJIL2) {
                            arrayList2.add(obj2);
                        }
                    }
                    size2 = arrayList2.size();
                }
                this.D = sb.subSequence(0, Math.max(0, iLJIILJJIL2 - size2));
                TextPaint paint2 = this.x.getPaint();
                Intrinsics.checkNotNullExpressionValue(paint2, "getPaint(...)");
                if (LJIIL(string3.subSequence(iLJIILJJIL2, string3.length()).toString(), paint2, maxTextWidth)) {
                    this.E = string3.subSequence(iLJIILJJIL2, string3.length());
                    return;
                }
                int iLJIILJJIL3 = LJIILJJIL(1, strLJIILIIL, charSequence.subSequence(iLJIILJJIL2, charSequence.length()));
                StringsKt.clear(sb);
                sb.append(charSequence.subSequence(iLJIILJJIL2, iLJIILJJIL3 + iLJIILJJIL2));
                if (TextUtils.isEmpty(strLJIILIIL)) {
                    sb.append("…");
                    String string4 = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                    str = string4;
                } else {
                    sb.append("…");
                    sb.append(strLJIILIIL);
                    str = sb;
                }
                this.E = str;
                return;
            } catch (Throwable th2) {
                th = th2;
                string = string3;
            }
        } else {
            sb.append(charSequence);
            sb.append(strLJIILIIL);
            String string5 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
            try {
                this.D = string5;
                return;
            } catch (Throwable th3) {
                th = th3;
                string = string5;
            }
        }
        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.int1.bar.w.vid206", "adjdes3", "java/lang/Throwable", ProfileManager.VERSION);
        CrashlyticsWrapper.log(6, "VideoDescBarrageItemView", th.getMessage());
        this.D = string;
    }

    public static boolean LJIIL(String str, TextPaint textPaint, int i) {
        if (textPaint.measureText(str) < i) {
            return true;
        }
        return false;
    }

    public final void LJIJI(DmtTextView dmtTextView, int i, TextExtraStruct extra) {
        if (i >= 0 && i < dmtTextView.getText().length()) {
            SpannableString spannableString = new SpannableString(dmtTextView.getText());
            Drawable drawable = AppCompatResources.getDrawable(getContext(), R.drawable.__res_0x7f0827fa);
            if (drawable != null) {
                drawable.setTint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.white));
                drawable.setBounds(new Rect(0, 0, (int) dmtTextView.getTextSize(), (int) dmtTextView.getTextSize()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new CenterImageSpan(drawable), i, i + 1, 33);
            }
            dmtTextView.setText(spannableString);
            Intrinsics.checkNotNullParameter(extra, "extra");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoDescBarrageItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMItemView(), R.id.root);
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        AvatarImageView avatarImageView = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.r = avatarImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.s = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.bpj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f10931t = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.si5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.u = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.vj3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.v = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.desc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.w = dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.fv1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        DmtTextView dmtTextView2 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.x = dmtTextView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.f8v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.y = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.ru0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.z = (VideoMusicTitleLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.bpn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.A = (BarrageTagLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.d1r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.B = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        this.I = "";
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnLongClickListener() { // from class: X.0RvS
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC715630RvS.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC715630RvS viewOnLongClickListenerC715630RvS, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC715630RvS.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.w.VideoDescBarrageItemView$1", "com_ss_android_ugc_aweme_interaction_barrage_widget_VideoDescBarrageItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                Function1<C715600RvP, Unit> mActionListener = viewOnLongClickListenerC715630RvS.a.getMActionListener();
                if (mActionListener != null) {
                    mActionListener.invoke(new C715600RvP("long_click_item", (User) null, 6));
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS54S0100000_17(this, 16));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageView, new ACListenerS54S0100000_17(this, 17));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS54S0100000_17(this, 18));
        dmtTextView.setMaxWidth(getMaxTextWidth());
        dmtTextView2.setMaxWidth(getMaxTextWidth());
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f081cf7);
        addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1384120m0t(context, this));
    }

    public final int LJIILJJIL(int i, String str, CharSequence charSequence) {
        int length = charSequence.length() - 1;
        StringBuilder sb = new StringBuilder();
        TextPaint paint = this.w.getPaint();
        int maxTextWidth = getMaxTextWidth();
        int i2 = 0;
        if (i == 0 && this.F != null) {
            maxTextWidth = RangesKt___RangesKt.coerceAtLeast(maxTextWidth - this.G, 0);
        }
        Intrinsics.checkNotNull(paint);
        if (LJIIL(charSequence.toString(), paint, maxTextWidth)) {
            return charSequence.length();
        }
        int i3 = 0;
        boolean z = false;
        while (i2 <= length) {
            i3++;
            StringsKt.clear(sb);
            if (i2 == length || (i2 == length - 1 && LJIIL(LJIJ(str, i2, i, charSequence), paint, maxTextWidth) && !LJIIL(LJIJ(str, length, i, charSequence), paint, maxTextWidth))) {
                break;
            }
            int i4 = ((length - i2) / 2) + i2;
            if (Character.isLowSurrogate(charSequence.charAt(i4))) {
                i4--;
                z = true;
            }
            sb.append(LJIJ(str, i4, i, charSequence));
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (LJIIL(string, paint, maxTextWidth)) {
                i2 = i4;
            } else {
                length = i4;
            }
            if (i2 + 2 == length && z) {
                return i2;
            }
            if (i3 > 20) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loop much time desc: ");
                sb2.append((Object) charSequence);
                CrashlyticsWrapper.log(6, "VideoDescBarrageItemView", StringBuilderCache.release(sb2));
                return i2;
            }
        }
        return i2;
    }

    public static String LJIJ(String str, int i, int i2, CharSequence charSequence) {
        StringBuilder sb = new StringBuilder();
        if (i2 == 0) {
            return charSequence.subSequence(0, i).toString();
        }
        sb.append(charSequence.subSequence(0, i));
        sb.append("…");
        sb.append(str);
        String string = sb.toString();
        Intrinsics.checkNotNull(string);
        return string;
    }
}
