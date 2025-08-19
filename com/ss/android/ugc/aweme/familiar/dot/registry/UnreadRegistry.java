package com.ss.android.ugc.aweme.familiar.dot.registry;

import X.C0G0D;
import X.C1023880cdr;
import X.C157S;
import X.C158Z;
import X.C1D3X;
import X.C1D3Z;
import X.C1D4H;
import X.C1D4K;
import X.C1D4L;
import X.C1D4N;
import X.C1D4P;
import X.C1D4R;
import X.C205105157k;
import X.C21290118Dg;
import X.C216600ll;
import X.C216700lm;
import X.C2200651Axo;
import X.C2254021D4b;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.notice.FTDSimpleUser;
import com.ss.android.ugc.aweme.familiar.notice.FamiliarDotNoticeSettingManager;
import com.ss.android.ugc.aweme.familiar.notice.IFTDRegistry;
import com.ss.android.ugc.aweme.familiar.param.FamiliarDotType;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.message.model.SimpleUser;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS112S0110000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes44.dex */
public final class UnreadRegistry implements IFTDRegistry {
    public static volatile UnreadRegistry LIZLLL;
    public String LIZ;
    public List<String> LIZIZ;
    public boolean LIZJ;

    public static UnreadRegistry LJII() {
        if (LIZLLL == null) {
            synchronized (UnreadRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new UnreadRegistry();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.IFTDRegistry
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.IFTDRegistry
    public final int getPriority() {
        return 1000;
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.IFTDRegistry
    public final FamiliarDotType getType() {
        return FamiliarDotType.TRUE_DOT_UNREAD;
    }

    public final boolean LJIIJ() {
        boolean z = C216700lm.LIZ;
        if (!C216700lm.LIZ) {
            LJIIIZ("preCheckTimeSuccess", "unread avatar return by FriendsTabYellowNumAvatarIconExperiment");
            return false;
        }
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            if (!FamiliarTabService.INSTANCE.dotService().LJIILL()) {
                LJIIIZ("preCheckTimeSuccess", "unread avatar return by !enableFriendsTabYellowNumAvatarIcon");
                return false;
            }
            if (!FamiliarDotNoticeSettingManager.LIZ.LIZ()) {
                LJIIIZ("preCheckTimeSuccess", "unread avatar return by !isFamiliarDotNoticeSettingOpened");
                return false;
            }
            return true;
        }
        LJIIIZ("preCheckTimeSuccess", "unread avatar return by Mode");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x017c A[LOOP:3: B:55:0x0176->B:57:0x017c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0190 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0191 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.familiar.notice.FTDSimpleUser> LJIIIIZZ() {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.dot.registry.UnreadRegistry.LJIIIIZZ():java.util.List");
    }

    public static FTDSimpleUser LJI(C2200651Axo c2200651Axo) {
        FTDSimpleUser fTDSimpleUser = new FTDSimpleUser(String.valueOf(c2200651Axo.LJFF()));
        UrlStruct urlStructLIZ = c2200651Axo.LIZ();
        if (urlStructLIZ != null) {
            UrlModel urlModel = new UrlModel();
            urlModel.setUri(urlStructLIZ.getUriImpl());
            urlModel.setUrlList(urlStructLIZ.getUrlListImpl());
            fTDSimpleUser.setAvatarThumb(urlModel);
        }
        String strLIZIZ = c2200651Axo.LIZIZ();
        if (strLIZIZ != null) {
            fTDSimpleUser.setNickName(strLIZIZ);
        }
        fTDSimpleUser.setUid(String.valueOf(c2200651Axo.LIZJ()));
        return fTDSimpleUser;
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.IFTDRegistry
    public final void LIZ(String uid) {
        String string;
        C205105157k c205105157k;
        C205105157k c205105157k2;
        C2200651Axo c2200651AxoLJIIIIZZ;
        C205105157k c205105157k3;
        List<C2200651Axo> listLIZJ;
        Iterator<C2200651Axo> it;
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (uid.length() != 0) {
            C157S c157sLJJIJL = C158Z.LIZIZ.LJJIJL(53);
            if (C1023880cdr.LIZ()) {
                if (c157sLJJIJL == null || TextUtils.isEmpty(uid) || (c205105157k3 = c157sLJJIJL.LJII) == null || (listLIZJ = c205105157k3.LIZJ()) == null || (it = listLIZJ.iterator()) == null) {
                    return;
                }
                while (it.hasNext()) {
                    if (TextUtils.equals(String.valueOf(it.next().LIZJ()), uid)) {
                        it.remove();
                    }
                }
                return;
            }
            if (c157sLJJIJL != null && (c205105157k2 = c157sLJJIJL.LJII) != null && (c2200651AxoLJIIIIZZ = c205105157k2.LJIIIIZZ()) != null) {
                string = Long.valueOf(c2200651AxoLJIIIIZZ.LIZJ()).toString();
            } else {
                string = null;
            }
            if (!Intrinsics.areEqual(string, uid) || (c205105157k = c157sLJJIJL.LJII) == null) {
                return;
            }
            c205105157k.LJIIJJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.IFTDRegistry
    public final void LJ(Aweme aweme) {
        String string;
        C205105157k c205105157k;
        C205105157k c205105157k2;
        C2200651Axo c2200651AxoLJIIIIZZ;
        C205105157k c205105157k3;
        List<C2200651Axo> listLIZJ;
        Iterator<C2200651Axo> it;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid = aweme.getAid();
        if (aid != null && aid.length() != 0 && aid.length() != 0) {
            C157S c157sLJJIJL = C158Z.LIZIZ.LJJIJL(53);
            if (C1023880cdr.LIZ()) {
                if (c157sLJJIJL == null || TextUtils.isEmpty(aid) || (c205105157k3 = c157sLJJIJL.LJII) == null || (listLIZJ = c205105157k3.LIZJ()) == null || (it = listLIZJ.iterator()) == null) {
                    return;
                }
                while (it.hasNext()) {
                    if (TextUtils.equals(String.valueOf(it.next().LJFF()), aid)) {
                        it.remove();
                    }
                }
                return;
            }
            if (c157sLJJIJL != null && (c205105157k2 = c157sLJJIJL.LJII) != null && (c2200651AxoLJIIIIZZ = c205105157k2.LJIIIIZZ()) != null) {
                string = Long.valueOf(c2200651AxoLJIIIIZZ.LJFF()).toString();
            } else {
                string = null;
            }
            if (!Intrinsics.areEqual(string, aid) || (c205105157k = c157sLJJIJL.LJII) == null) {
                return;
            }
            c205105157k.LJIIJJI();
        }
    }

    @Override // X.C1D44
    public final C1D4K LJFF(C1D3Z trigger) {
        Set<String> setLJFF;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        boolean z3 = true;
        boolean z4 = false;
        Lazy lazy = NoticeManager.LIZ;
        int iLJI = NoticeManager.LJI(new int[]{53});
        if (C1D4H.LIZJ()) {
            iLJI = 0;
        }
        if (!FamiliarDotNoticeSettingManager.LIZ.LIZ()) {
            iLJI = 0;
        }
        if (C1D3X.LIZ.LIZ()) {
            iLJI = RangesKt___RangesKt.coerceAtMost(iLJI, C21290118Dg.LIZ.LIZ());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("黄点降级 familiar unread ui Count = ");
            sb.append(iLJI);
            LJIIIZ("getUiCount", StringBuilderCache.release(sb));
        }
        if (iLJI >= 99) {
            iLJI = RangesKt___RangesKt.coerceAtMost(iLJI, 99);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("黄点达到 99 familiar unread ui Count = ");
            sb2.append(iLJI);
            LJIIIZ("getUiCount", StringBuilderCache.release(sb2));
        }
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iLJI, 0);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("finally familiar unread ui Count = ");
        sb3.append(iCoerceAtLeast);
        LJIIIZ("getUiCount", StringBuilderCache.release(sb3));
        C205105157k c205105157kLIZIZ = NoticeManager.LIZIZ(53);
        if (c205105157kLIZIZ != null && (setLJFF = c205105157kLIZIZ.LJFF()) != null && !setLJFF.isEmpty()) {
            String str = this.LIZ;
            List<String> list = this.LIZIZ;
            if (str != null && str.length() != 0 && C0G0D.LIZLLL(Boolean.valueOf(setLJFF.contains(str)))) {
                z = true;
            } else {
                z = false;
            }
            if (list == null || list.isEmpty() || ((list instanceof Collection) && list.isEmpty())) {
                z2 = false;
                if (!z && !z2) {
                    z3 = false;
                }
                z4 = z3;
            } else {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    if (setLJFF.contains(it.next())) {
                        z2 = true;
                        break;
                    }
                }
                z2 = false;
                if (!z) {
                    z3 = false;
                }
                z4 = z3;
            }
        }
        this.LIZJ = z4;
        ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(this, 97);
        C1D4P c1d4p = new C1D4P(iCoerceAtLeast);
        aLambdaS932S0100000_48.invoke(c1d4p);
        return new C1D4K(c1d4p);
    }

    public final void LJIIIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" - ");
        sb.append(str2);
        C1D4H.LIZLLL(this, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.IFTDRegistry
    public final boolean LIZLLL(C1D3Z trigger, C1D4K data) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(data, "data");
        if (C1D4H.LIZJ()) {
            return false;
        }
        if (!FamiliarDotNoticeSettingManager.LIZ.LIZ()) {
            LJIIIZ("canShowDot", "不展示红点:通知开关未开启");
            return false;
        }
        if (data.LIZ <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.IFTDRegistry
    public final C1D4L LIZJ(C1D3Z trigger, C1D4K data) {
        boolean z;
        ArrayList arrayList;
        String str;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(data, "data");
        int i = data.LIZ;
        if (C216600ll.LIZ) {
            String uid = null;
            if (this.LIZJ) {
                this.LIZIZ = null;
                this.LIZ = null;
            } else if (data.LIZJ == null && data.LIZLLL == null) {
                List<String> list = this.LIZIZ;
                if ((list != null && !list.isEmpty()) || ((str = this.LIZ) != null && str.length() != 0)) {
                    z = true;
                }
            } else {
                List<FTDSimpleUser> list2 = data.LIZLLL;
                if (list2 != null) {
                    arrayList = new ArrayList();
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        String uid2 = ((SimpleUser) it.next()).getUid();
                        if (uid2 != null) {
                            arrayList.add(uid2);
                        }
                    }
                } else {
                    arrayList = null;
                }
                this.LIZIZ = arrayList;
                FTDSimpleUser fTDSimpleUser = data.LIZJ;
                if (fTDSimpleUser != null) {
                    uid = fTDSimpleUser.getUid();
                }
                this.LIZ = uid;
            }
            z = false;
        } else {
            z = false;
        }
        Bundle bundle = new Bundle();
        C1D4H.LJ(bundle, "familiar_new_update_number_dot");
        bundle.putString("dot_type", "number_dot");
        bundle.putInt("real_count", i);
        Lazy lazy = NoticeManager.LIZ;
        bundle.putInt("familiar_real_count", NoticeManager.LJI(new int[]{53}));
        bundle.putInt("familiar_ui_count", i);
        C1D4R c1d4r = new C1D4R(bundle, i, new C2254021D4b(true, true, true));
        ALambdaS112S0110000_48 aLambdaS112S0110000_48 = new ALambdaS112S0110000_48(z, data, 0);
        C1D4N c1d4n = new C1D4N(c1d4r);
        aLambdaS112S0110000_48.invoke(c1d4n);
        return new C1D4L(c1d4n);
    }
}
