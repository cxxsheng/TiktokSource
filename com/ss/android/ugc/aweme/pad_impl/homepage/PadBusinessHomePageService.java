package com.ss.android.ugc.aweme.pad_impl.homepage;

import X.C1021100cZN;
import X.C109X;
import X.C10A1;
import X.C1758760vl9;
import X.C192407109a;
import X.C19251910Di;
import X.C19252010Dj;
import X.C1FFA;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment;
import com.ss.android.ugc.aweme.pad_api.business.homepage.IPadBusinessHomePageService;
import com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment;
import com.ss.android.ugc.aweme.pad_impl.channel.common.preloader.ChannelDataPreLoader;
import com.ss.android.ugc.aweme.pad_impl.channel.feed.PadFullFeedTabExtensionsFactory;
import com.ss.android.ugc.aweme.pad_impl.experiment.LargeScreenCommonExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadHomePageServiceMultiAppsExperiment;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PadBusinessHomePageService implements IPadBusinessHomePageService {
    public static volatile PadBusinessHomePageService LIZ;

    public static PadBusinessHomePageService LJII() {
        if (LIZ == null) {
            synchronized (PadBusinessHomePageService.class) {
                if (LIZ == null) {
                    LIZ = new PadBusinessHomePageService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.IPadBusinessHomePageService
    public final HashMap<String, Integer> LIZLLL() {
        if (!PadHomePageServiceMultiAppsExperiment.LIZ()) {
            return null;
        }
        return LargeScreenCommonExperiment.LIZ().LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.IPadBusinessHomePageService
    public final void LIZJ(String pageKey) {
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        if (!PadHomePageServiceMultiAppsExperiment.LIZ()) {
            return;
        }
        ChannelDataPreLoader.LIZ(pageKey);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.IPadBusinessHomePageService
    public final DuxTextView.TextSpec LIZIZ(BreakPointClass windowSize) {
        Intrinsics.checkNotNullParameter(windowSize, "windowSize");
        if (!PadHomePageServiceMultiAppsExperiment.LIZ()) {
            return C192407109a.LIZJ(windowSize);
        }
        return C192407109a.LIZJ(windowSize);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.IPadBusinessHomePageService
    public final C1758760vl9 LJFF(BreakPointClass windowSizeClass) {
        Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
        if (!PadHomePageServiceMultiAppsExperiment.LIZ()) {
            return C192407109a.LIZ(windowSizeClass);
        }
        return C192407109a.LIZ(windowSizeClass);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.IPadBusinessHomePageService
    public final void LJI(String tabID, String previousPage) {
        Intrinsics.checkNotNullParameter(tabID, "tabID");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        if (!PadHomePageServiceMultiAppsExperiment.LIZ()) {
            return;
        }
        C1021100cZN.LIZ.put(tabID, previousPage);
    }

    public static FullScreenFeedFragment LJIIIIZZ(String key, String str) {
        C109X.LIZIZ("PadHomeTab", "no url path,empty full page return");
        FullScreenFeedFragment fullScreenFeedFragment = new FullScreenFeedFragment();
        C19252010Dj c19252010Dj = new C19252010Dj("", null);
        String str2 = c19252010Dj.LIZ;
        C19251910Di c19251910Di = c19252010Dj.LIZIZ;
        FullFeedExtensionsFactory.Companion companion = FullFeedExtensionsFactory.w0;
        PadFullFeedTabExtensionsFactory padFullFeedTabExtensionsFactory = new PadFullFeedTabExtensionsFactory(key, str2, str, c19251910Di);
        companion.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        FullFeedExtensionsFactory.Companion.LIZIZ.put(key, padFullFeedTabExtensionsFactory);
        Bundle bundle = new Bundle();
        bundle.putString("FullFeedExtensionsFactoryKey", key);
        fullScreenFeedFragment.setArguments(bundle);
        return fullScreenFeedFragment;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.IPadBusinessHomePageService
    public final RecyclerView.ItemDecoration LIZ(int i, int i2, int i3) {
        if (!PadHomePageServiceMultiAppsExperiment.LIZ()) {
            return null;
        }
        return new C10A1(i, i2, i3);
    }

    public static void LJIIIZ(String str, BasePadGridTabFragment basePadGridTabFragment, C1FFA c1ffa, String str2) {
        boolean zBooleanValue;
        Boolean boolLIZ;
        Boolean boolLIZJ;
        String strLJFF;
        Bundle bundle = new Bundle();
        if (c1ffa != null && (strLJFF = c1ffa.LJFF()) != null) {
            str2 = strLJFF;
        }
        bundle.putString("page_key", str2);
        boolean zBooleanValue2 = false;
        if (c1ffa != null && (boolLIZJ = c1ffa.LIZJ()) != null) {
            zBooleanValue = boolLIZJ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        bundle.putBoolean("EXTRA_NEED_CACHE", zBooleanValue);
        if (c1ffa != null && (boolLIZ = c1ffa.LIZ()) != null) {
            zBooleanValue2 = boolLIZ.booleanValue();
        }
        bundle.putBoolean("adapter_light_mode", zBooleanValue2);
        bundle.putString("tab_id", str);
        basePadGridTabFragment.setArguments(bundle);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01c7, code lost:
    
        if (X.C2384211IEu.LIZIZ.LJII() == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01c9, code lost:
    
        com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService.LIZ.getClass();
        r5 = X.C1268960j19.LIZ().LJFF();
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01d6, code lost:
    
        if (r23 == null) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01d8, code lost:
    
        r8 = r23.LJII();
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01dc, code lost:
    
        if (r8 == null) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01de, code lost:
    
        r0 = X.C778990UaM.LIZ(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01e6, code lost:
    
        if (r0 == null) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01e9, code lost:
    
        if (r6 != null) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01eb, code lost:
    
        r0 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01ec, code lost:
    
        r5 = LJIIIIZZ("homepage_mediumvideo", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01f1, code lost:
    
        r0 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01f3, code lost:
    
        r5 = new X.C1009120cG3();
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01f9, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01fb, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01fd, code lost:
    
        r7 = r0.getQueryParameter("source_path");
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0201, code lost:
    
        if (r7 != null) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0203, code lost:
    
        r7 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0208, code lost:
    
        if (r7.length() <= 0) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x020a, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x020c, code lost:
    
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x020d, code lost:
    
        if (r7 == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x020f, code lost:
    
        r7 = r0.getQueryParameter("skylight_type");
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0215, code lost:
    
        if (r7 == null) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0217, code lost:
    
        r14 = java.lang.Integer.valueOf(java.lang.Integer.parseInt(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0220, code lost:
    
        r14 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0221, code lost:
    
        if (r14 == null) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0224, code lost:
    
        r13 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0226, code lost:
    
        r14.intValue();
        r15 = r0.getQueryParameter("hybrid_skylight_schema");
        r16 = r0.getQueryParameter("native_skylight_type");
        r7 = r0.getQueryParameter("skylight_width");
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x023d, code lost:
    
        if (r7 == null) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x023f, code lost:
    
        r17 = java.lang.Integer.valueOf(java.lang.Integer.parseInt(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0247, code lost:
    
        r7 = r0.getQueryParameter("skylight_height");
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x024d, code lost:
    
        if (r7 == null) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x024f, code lost:
    
        r18 = java.lang.Integer.valueOf(java.lang.Integer.parseInt(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0257, code lost:
    
        r13 = new X.C19251910Di(r14, r15, r16, r17, r18);
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x025a, code lost:
    
        r0 = r0.getQueryParameter("source_path");
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0260, code lost:
    
        if (r0 != null) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0263, code lost:
    
        r18 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0266, code lost:
    
        r17 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0269, code lost:
    
        r0 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x026a, code lost:
    
        r7 = new X.C19252010Dj(r0, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x026e, code lost:
    
        r7 = new X.C19252010Dj("", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0274, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0275, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r11, "c.s.a.u.aw.pad.cha1.f.pad32", "gpadfufecon", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r7 = com.bytedance.memoryx.StringBuilderCache.get();
        r7.append("url decode error:url=");
        r7.append(r8);
        r7.append(",error:");
        r7.append(r11.getMessage());
        X.C1021100cZN.LIZ(-2, r20, com.bytedance.memoryx.StringBuilderCache.release(r7));
        r7 = new X.C19252010Dj("", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02a5, code lost:
    
        r7 = new X.C19252010Dj("", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02de, code lost:
    
        if (r6 != null) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x02e0, code lost:
    
        r6 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02e5, code lost:
    
        return LJIIIIZZ(r20, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:?, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f6, code lost:
    
        if (r22.equals("live_activity") == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0100, code lost:
    
        if (r22.equals("pad_feed") == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x010a, code lost:
    
        if (r22.equals("lynx") == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0114, code lost:
    
        if (r22.equals("game") == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x011e, code lost:
    
        if (r22.equals("feed") == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x015b, code lost:
    
        if (r22.equals("hybrid") == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x015f, code lost:
    
        if (r23 == null) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0161, code lost:
    
        r4 = r23.LJII();
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0165, code lost:
    
        if (r4 == null) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x016b, code lost:
    
        if (r4.length() != 0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x016d, code lost:
    
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x016e, code lost:
    
        if (r12 == false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0170, code lost:
    
        X.C1021100cZN.LIZ(-2, r20, "hybrid page with empty schema");
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x017a, code lost:
    
        return new X.C555160LjD();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x017b, code lost:
    
        r5 = com.ss.android.ugc.aweme.specact.feedtab.FeedTabUgServiceImpl.LIZLLL().LIZJ(r4, r22);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0183, code lost:
    
        if (r5 != null) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0185, code lost:
    
        r3 = com.bytedance.memoryx.StringBuilderCache.get();
        r3.append("get hybrid page error,schema:");
        r3.append(r4);
        X.C1021100cZN.LIZ(-2, r20, com.bytedance.memoryx.StringBuilderCache.release(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x019d, code lost:
    
        return new X.C555160LjD();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01a3, code lost:
    
        if (r23 == null) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01a5, code lost:
    
        r0 = r23.LJII();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01a9, code lost:
    
        if (r0 == null) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01af, code lost:
    
        if (r0.length() == 0) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01b1, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01b2, code lost:
    
        if (r0 == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01b4, code lost:
    
        X.C1021100cZN.LIZ(-2, r20, "extraInfo?.urlPath is null or empty");
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01bf, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r20, "homepage_mediumvideo_feed") == false) goto L113;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.IPadBusinessHomePageService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.fragment.app.Fragment LJ(java.lang.String r20, java.lang.String r21, java.lang.String r22, X.C1FFA r23) {
        /*
            Method dump skipped, instructions count: 818
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.homepage.PadBusinessHomePageService.LJ(java.lang.String, java.lang.String, java.lang.String, X.1FFA):androidx.fragment.app.Fragment");
    }
}
