package com.ss.android.ugc.aweme.following.refactor.blocks;

import X.AbstractC19460410y7;
import X.C19460210y5;
import X.C19463010yX;
import X.C19464310yk;
import X.C2242161CiZ;
import X.C2242171Cia;
import X.C2242181Cib;
import X.C2242191Cic;
import X.C2242221Cif;
import X.C960950b0M;
import android.util.TypedValue;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.follow.view.MultiLabelView;
import com.ss.android.ugc.aweme.profile.model.FollowListInformationStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserInfoFollowLabel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS17S2300000_48;
import kotlin.jvm.internal.ALambdaS73S1300000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes44.dex */
public final class MultiIconLabelCellBlock extends AbstractC19460410y7<C19463010yX, C19464310yk> {
    @Override // X.InterfaceC19460510y8
    public final String getTag() {
        return "multi_label_block";
    }

    @Override // X.AbstractC19460410y7
    public final void LJ() {
        MultiLabelView multiLabelView;
        double d;
        float f;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        double d7;
        double d8;
        View view = this.LIZ;
        if ((view instanceof MultiLabelView) && (multiLabelView = (MultiLabelView) view) != null) {
            C19464310yk c19464310yk = (C19464310yk) this.LIZIZ;
            double d9 = 14.0d;
            if (c19464310yk != null) {
                d = c19464310yk.LJIIIZ;
            } else {
                d = 14.0d;
            }
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, ((float) d) * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            C19464310yk c19464310yk2 = (C19464310yk) this.LIZIZ;
            if (c19464310yk2 != null) {
                d9 = c19464310yk2.LJIIJ;
            }
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, ((float) d9) * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            C19464310yk c19464310yk3 = (C19464310yk) this.LIZIZ;
            if (c19464310yk3 != null) {
                f = c19464310yk3.LJ;
            } else {
                f = 11.0f;
            }
            float fApplyDimension = TypedValue.applyDimension(1, f * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            ArrayList arrayList = new ArrayList();
            C2242191Cic c2242191Cic = new C2242191Cic("tag_loyal_fan");
            c2242191Cic.LIZJ = -2;
            c2242191Cic.LIZLLL = -2;
            c2242191Cic.LJII = "铁粉";
            c2242191Cic.LJIIIIZZ = Float.valueOf(fApplyDimension);
            c2242191Cic.LJIIIZ = 0;
            c2242191Cic.LJIIJ = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E2314E"));
            C2242161CiZ c2242161CiZ = new C2242161CiZ(null, null, 7);
            double d10 = 2.0d;
            c2242161CiZ.LIZIZ = Double.valueOf(2.0d);
            C960950b0M c960950b0M = new C960950b0M(0);
            c960950b0M.LIZ = 0.5d;
            c960950b0M.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99FE2C55");
            c2242161CiZ.LIZJ = c960950b0M;
            c2242191Cic.LJIIL = c2242161CiZ;
            C2242171Cia c2242171Cia = new C2242171Cia(0);
            C19464310yk c19464310yk4 = (C19464310yk) this.LIZIZ;
            double d11 = 3.0d;
            if (c19464310yk4 != null) {
                d2 = c19464310yk4.LJFF;
            } else {
                d2 = 3.0d;
            }
            c2242171Cia.LIZ = d2;
            if (c19464310yk4 != null) {
                d11 = c19464310yk4.LJI;
            }
            c2242171Cia.LIZJ = d11;
            double d12 = 1.0d;
            if (c19464310yk4 != null) {
                d3 = c19464310yk4.LJII;
            } else {
                d3 = 1.0d;
            }
            c2242171Cia.LIZIZ = d3;
            if (c19464310yk4 != null) {
                d12 = c19464310yk4.LJIIIIZZ;
            }
            c2242171Cia.LIZLLL = d12;
            c2242191Cic.LJFF = c2242171Cia;
            C2242181Cib c2242181Cib = new C2242181Cib(0);
            if (c19464310yk4 != null) {
                d4 = c19464310yk4.LJIIJJI;
            } else {
                d4 = 2.0d;
            }
            c2242181Cib.LIZ = d4;
            if (c19464310yk4 != null) {
                d5 = c19464310yk4.LJIIL;
            } else {
                d5 = 2.0d;
            }
            c2242181Cib.LIZJ = d5;
            c2242191Cic.LJ = c2242181Cib;
            arrayList.add(c2242191Cic);
            C2242221Cif c2242221Cif = new C2242221Cif("tag_fans_club");
            c2242221Cif.LIZJ = iRoundToInt;
            c2242221Cif.LIZLLL = iRoundToInt2;
            C2242181Cib c2242181Cib2 = new C2242181Cib(0);
            C19464310yk c19464310yk5 = (C19464310yk) this.LIZIZ;
            if (c19464310yk5 != null) {
                d6 = c19464310yk5.LJIIJJI;
            } else {
                d6 = 2.0d;
            }
            c2242181Cib2.LIZ = d6;
            if (c19464310yk5 != null) {
                d7 = c19464310yk5.LJIIL;
            } else {
                d7 = 2.0d;
            }
            c2242181Cib2.LIZJ = d7;
            c2242221Cif.LJ = c2242181Cib2;
            arrayList.add(c2242221Cif);
            C2242221Cif c2242221Cif2 = new C2242221Cif("tag_vip");
            c2242221Cif2.LIZJ = iRoundToInt;
            c2242221Cif2.LIZLLL = iRoundToInt2;
            C2242181Cib c2242181Cib3 = new C2242181Cib(0);
            C19464310yk c19464310yk6 = (C19464310yk) this.LIZIZ;
            if (c19464310yk6 != null) {
                d8 = c19464310yk6.LJIIJJI;
            } else {
                d8 = 2.0d;
            }
            c2242181Cib3.LIZ = d8;
            if (c19464310yk6 != null) {
                d10 = c19464310yk6.LJIIL;
            }
            c2242181Cib3.LIZJ = d10;
            c2242221Cif2.LJ = c2242181Cib3;
            arrayList.add(c2242221Cif2);
            multiLabelView.LIZLLL(arrayList);
        }
    }

    @Override // X.AbstractC19460410y7
    public final void LIZIZ(C19463010yX data) {
        String str;
        List<UserInfoFollowLabel> followLabelList;
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(data);
        User user = data.LIZ;
        C19460210y5 c19460210y5 = this.LJFF;
        if (c19460210y5 == null || (str = c19460210y5.LIZ) == null) {
            str = "";
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        View view = this.LIZ;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.follow.view.MultiLabelView");
        MultiLabelView multiLabelView = (MultiLabelView) view;
        multiLabelView.setVisibility(8);
        multiLabelView.setAllIconVisibility(8);
        FollowListInformationStruct followListInfoStruct = user.getFollowListInfoStruct();
        if (followListInfoStruct != null && (followLabelList = followListInfoStruct.getFollowLabelList()) != null && !followLabelList.isEmpty()) {
            for (UserInfoFollowLabel userInfoFollowLabel : followLabelList) {
                switch (userInfoFollowLabel.getLabelType()) {
                    case 16:
                        multiLabelView.LJI("tag_loyal_fan", new ALambdaS17S2300000_48(userInfoFollowLabel, user, str, this, curUserId, 0));
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        multiLabelView.LJFF("tag_fans_club", new ALambdaS73S1300000_48(userInfoFollowLabel, this, user, str, 2));
                        break;
                    case 18:
                    case 19:
                        multiLabelView.LJFF("tag_vip", new ALambdaS73S1300000_48(userInfoFollowLabel, this, user, str, 3));
                        break;
                }
            }
            multiLabelView.setVisibility(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiIconLabelCellBlock(MultiLabelView view, C19464310yk config) {
        super(view, config, 4);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIIIZ(com.ss.android.ugc.aweme.profile.model.User r6, java.lang.String r7, java.lang.String r8) {
        /*
            r5 = this;
            M extends X.10xs r0 = r5.LIZIZ
            X.10yk r0 = (X.C19464310yk) r0
            if (r0 == 0) goto La7
            boolean r1 = r0.LIZ
            r0 = 1
            if (r1 != r0) goto La7
        Lb:
            java.lang.String r4 = ""
            if (r0 == 0) goto L93
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r1 = r0.getCurUserId()
            if (r1 != 0) goto L1a
            r1 = r4
        L1a:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r0 = r0.getCurSecUserId()
            if (r0 == 0) goto L25
            r4 = r0
        L25:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r2 = r0.getCurUser()
            java.lang.String r0 = "getCurUser(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.String r0 = ""
            java.lang.String r3 = com.ss.android.ugc.aweme.userservice.api.UserNameUtils.LIZIZ(r2, r0)
        L38:
            com.bytedance.android.livesdkapi.util.url.UrlBuilder r2 = new com.bytedance.android.livesdkapi.util.url.UrlBuilder
            r2.<init>(r7)
            java.lang.String r0 = "anchor_id"
            r2.addParam(r0, r1)
            java.lang.String r0 = "sec_anchor_id"
            r2.addParam(r0, r4)
            java.lang.String r0 = "nickname"
            r2.addParam(r0, r3)
            java.lang.String r0 = "request_page"
            r2.addParam(r0, r8)
            java.lang.String r1 = r2.build()
            com.bytedance.android.livesdkapi.util.url.UrlBuilder r2 = new com.bytedance.android.livesdkapi.util.url.UrlBuilder
            java.lang.String r0 = "sslocal://webcast_webview"
            r2.<init>(r0)
            java.lang.String r0 = "url"
            r2.addParam(r0, r1)
            java.lang.String r0 = "landscape_custom_gravity"
            java.lang.String r1 = "1"
            r2.addParam(r0, r1)
            java.lang.String r0 = "hide_nav_bar"
            r2.addParam(r0, r1)
            java.lang.String r1 = "type"
            java.lang.String r0 = "popup"
            r2.addParam(r1, r0)
            java.lang.String r1 = "gravity"
            java.lang.String r0 = "bottom"
            r2.addParam(r1, r0)
            java.lang.String r1 = "height"
            java.lang.String r0 = "568"
            r2.addParam(r1, r0)
            java.lang.String r1 = "mask_alpha"
            java.lang.String r0 = "0.34"
            r2.addParam(r1, r0)
            java.lang.String r1 = r2.build()
            java.lang.String r0 = "build(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L93:
            java.lang.String r1 = r6.getUid()
            if (r1 != 0) goto L9a
            r1 = r4
        L9a:
            java.lang.String r0 = r6.getSecUid()
            if (r0 != 0) goto La1
            r0 = r4
        La1:
            java.lang.String r3 = com.ss.android.ugc.aweme.userservice.api.UserNameUtils.LIZIZ(r6, r4)
            r4 = r0
            goto L38
        La7:
            r0 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.refactor.blocks.MultiIconLabelCellBlock.LJIIIZ(com.ss.android.ugc.aweme.profile.model.User, java.lang.String, java.lang.String):java.lang.String");
    }
}
