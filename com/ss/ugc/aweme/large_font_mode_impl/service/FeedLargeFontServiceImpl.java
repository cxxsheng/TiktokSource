package com.ss.ugc.aweme.large_font_mode_impl.service;

import X.C1679920thz;
import X.InterfaceC1679900thx;
import X.InterfaceC1679980ti5;
import X.InterfaceC987230bgk;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.IFeedLargeFontService;
import com.ss.ugc.aweme.large_font_mode_impl.cache.FontUserSetting;
import com.ss.ugc.aweme.large_font_mode_impl.settings.FeedLargeFontAdaptation;
import com.ss.ugc.aweme.large_font_mode_impl.settings.FeedLargeFontAdaptationSmallExp;
import com.ss.ugc.aweme.large_font_mode_impl.settings.FeedLargeFontAdaptationV2;
import com.ss.ugc.aweme.large_font_mode_impl.settings.FeedLargeFontAdaptationV3;
import com.ss.ugc.aweme.large_font_mode_impl.settings.FeedMusicInfoLargeFontAdaptation;
import com.ss.ugc.aweme.large_font_mode_impl.settings.opt2.FeedComponentPaddingAdjust;
import com.ss.ugc.aweme.large_font_mode_impl.settings.opt2.FeedLargeFontOptAuthor;
import com.ss.ugc.aweme.large_font_mode_impl.settings.opt2.FeedLargeFontOptAwemeTypeTag;
import com.ss.ugc.aweme.large_font_mode_impl.settings.opt2.FeedLargeFontOptBar;
import com.ss.ugc.aweme.large_font_mode_impl.settings.opt2.FeedLargeFontOptBtn;
import com.ss.ugc.aweme.large_font_mode_impl.settings.opt2.FeedLargeFontOptCocreate;
import com.ss.ugc.aweme.large_font_mode_impl.settings.opt2.FeedLargeFontOptDanmaku;
import com.ss.ugc.aweme.large_font_mode_impl.settings.opt2.FeedLargeFontOptInnerTimestamp;
import com.ss.ugc.aweme.large_font_mode_impl.settings.opt2.FeedLargeFontOptInteraction;
import com.ss.ugc.aweme.large_font_mode_impl.settings.opt2.FeedLargeFontOptLandscapeEntrance;
import com.ss.ugc.aweme.large_font_mode_impl.settings.opt2.FeedLargeFontOptMusic;
import com.ss.ugc.aweme.large_font_mode_impl.settings.opt2.FeedLargeFontOptOuterTimestamp;
import com.ss.ugc.aweme.large_font_mode_impl.settings.opt2.FeedLargeFontOptPoiCommentTag;
import com.ss.ugc.aweme.large_font_mode_impl.settings.opt2.FeedLargeFontOptRisk;
import com.ss.ugc.aweme.large_font_mode_impl.settings.opt2.FeedLargeFontOptTag;
import com.ss.ugc.aweme.large_font_mode_impl.settings.opt2.FeedLargeFontOptTitle;
import com.ss.ugc.aweme.large_font_mode_impl.settings.opt2.FeedLargeFontOptTitleAdTag;
import com.ss.ugc.aweme.large_font_mode_impl.settings.opt2.FeedLargeFontOptVerifiedIcon;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FeedLargeFontServiceImpl implements IFeedLargeFontService {
    public static volatile FeedLargeFontServiceImpl LIZ;

    public static FeedLargeFontServiceImpl LJIIIIZZ() {
        if (LIZ == null) {
            synchronized (FeedLargeFontServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FeedLargeFontServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IFeedLargeFontService
    public final InterfaceC1679980ti5 LIZJ() {
        return new InterfaceC1679980ti5() { // from class: X.0ti6
            @Override // X.InterfaceC1679980ti5
            public final Integer LJIILIIL() {
                if (!((Boolean) FeedComponentPaddingAdjust.LIZ.getValue()).booleanValue()) {
                    return null;
                }
                return 8;
            }

            @Override // X.InterfaceC1679980ti5
            public final C816660Vu1 LIZ() {
                if (((Boolean) FeedLargeFontOptAuthor.LIZ.getValue()).booleanValue() && C21620319cc.LIZIZ.LJ()) {
                    int i = C08WZ.LIZ[C1679920thz.LIZ().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                return new C816660Vu1(20, 28);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return new C816660Vu1(19, 27);
                    }
                    return null;
                }
                return null;
            }

            @Override // X.InterfaceC1679980ti5
            public final C1679960ti3 LIZIZ() {
                if (((Boolean) FeedLargeFontOptBtn.LIZ.getValue()).booleanValue() && C21620319cc.LIZIZ.LJ()) {
                    int i = C08WZ.LIZ[C1679920thz.LIZ().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                return new C1679960ti3(17, 18, 14, FeedFontMode.SCALE_130.getValue());
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return new C1679960ti3(15, 18, 14, FeedFontMode.SCALE_115.getValue());
                    }
                    return null;
                }
                return null;
            }

            @Override // X.InterfaceC1679980ti5
            public final C1670070tS6 LIZJ() {
                if (((Boolean) FeedLargeFontOptTag.LIZ.getValue()).booleanValue() && C21620319cc.LIZIZ.LJ()) {
                    int i = C08WZ.LIZ[C1679920thz.LIZ().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                return new C1670070tS6(14, 14, 22, 2);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return new C1670070tS6(13, 13, 22, 1);
                    }
                    return null;
                }
                return null;
            }

            @Override // X.InterfaceC1679980ti5
            public final C1347410l3g LIZLLL() {
                if (((Boolean) FeedLargeFontOptBar.LIZ.getValue()).booleanValue() && C21620319cc.LIZIZ.LJ()) {
                    int i = C08WZ.LIZ[C1679920thz.LIZ().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                return new C1347410l3g(22, 17, 17, 14, 14, 15);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return new C1347410l3g(20, 15, 15, 12, 13, 14);
                    }
                    return null;
                }
                return null;
            }

            @Override // X.InterfaceC1679980ti5
            public final C1670070tS6 LJ() {
                if (((Boolean) FeedLargeFontOptAwemeTypeTag.LIZ.getValue()).booleanValue() && C21620319cc.LIZIZ.LJ()) {
                    int i = C08WZ.LIZ[C1679920thz.LIZ().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                return new C1670070tS6(14, 14, 22, 2);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return new C1670070tS6(13, 13, 22, 1);
                    }
                    return null;
                }
                return null;
            }

            @Override // X.InterfaceC1679980ti5
            public final C815170Vrc LJFF() {
                if (((Boolean) FeedLargeFontOptRisk.LIZ.getValue()).booleanValue() && C21620319cc.LIZIZ.LJ()) {
                    int i = C08WZ.LIZ[C1679920thz.LIZ().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                return new C815170Vrc(14);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return new C815170Vrc(13);
                    }
                    return null;
                }
                return null;
            }

            @Override // X.InterfaceC1679980ti5
            public final C1679880thv LJI() {
                int i;
                if (((Boolean) FeedLargeFontOptTitle.LIZ.getValue()).booleanValue() && C21620319cc.LIZIZ.LJ()) {
                    if (C1679910thy.LIZ) {
                        i = 0;
                    } else {
                        i = -2;
                    }
                    int i2 = C08WZ.LIZ[C1679920thz.LIZ().ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                return new C1679880thv(19, 27, i + 2, 15, new C1680000ti7(19, 24), new C1679930ti0(FeedFontMode.SCALE_130.getValue(), 14), 4);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return new C1679880thv(17, 24, i + 2, 13, new C1680000ti7(17, 22), new C1679930ti0(FeedFontMode.SCALE_115.getValue(), 13), 2);
                    }
                    return null;
                }
                return null;
            }

            @Override // X.InterfaceC1679980ti5
            public final C1347190l3K LJII() {
                if (((Boolean) FeedLargeFontOptMusic.LIZ.getValue()).booleanValue() && C21620319cc.LIZIZ.LJ()) {
                    int i = C08WZ.LIZ[C1679920thz.LIZ().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                return new C1347190l3K(25, 19, 17);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return new C1347190l3K(23, 17, 15);
                    }
                    return null;
                }
                return null;
            }

            @Override // X.InterfaceC1679980ti5
            public final Integer LJIIIIZZ() {
                if (((Boolean) FeedLargeFontOptTitleAdTag.LIZ.getValue()).booleanValue() && C21620319cc.LIZIZ.LJ()) {
                    int i = C08WZ.LIZ[C1679920thz.LIZ().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                return 12;
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return 11;
                    }
                    return null;
                }
                return null;
            }

            @Override // X.InterfaceC1679980ti5
            public final C776840USp LJIIIZ() {
                if (((Boolean) FeedLargeFontOptTag.LIZ.getValue()).booleanValue() && C21620319cc.LIZIZ.LJ()) {
                    int i = C08WZ.LIZ[C1679920thz.LIZ().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                return new C776840USp(18, 15);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return new C776840USp(17, 14);
                    }
                    return null;
                }
                return null;
            }

            @Override // X.InterfaceC1679980ti5
            public final C776850USq LJIIJ() {
                if (((Boolean) FeedLargeFontOptBar.LIZ.getValue()).booleanValue() && C21620319cc.LIZIZ.LJ()) {
                    int i = C08WZ.LIZ[C1679920thz.LIZ().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                return new C776850USq(14, 23);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return new C776850USq(12, 21);
                    }
                    return null;
                }
                return null;
            }

            @Override // X.InterfaceC1679980ti5
            public final Integer LJIIJJI() {
                if (((Boolean) FeedLargeFontOptVerifiedIcon.LIZ.getValue()).booleanValue() && C21620319cc.LIZIZ.LJ()) {
                    int i = C08WZ.LIZ[C1679920thz.LIZ().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                return 20;
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return 19;
                    }
                    return null;
                }
                return null;
            }

            @Override // X.InterfaceC1679980ti5
            public final C23574095l LJIIL() {
                if (((Boolean) FeedLargeFontOptCocreate.LIZ.getValue()).booleanValue() && C21620319cc.LIZIZ.LJ()) {
                    int i = C08WZ.LIZ[C1679920thz.LIZ().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                return new C23574095l(34, 12, 6);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return new C23574095l(32, 11, 4);
                    }
                    return null;
                }
                return null;
            }

            @Override // X.InterfaceC1679980ti5
            public final C1670070tS6 LJIILJJIL() {
                if (((Boolean) FeedLargeFontOptPoiCommentTag.LIZ.getValue()).booleanValue() && C21620319cc.LIZIZ.LJ()) {
                    int i = C08WZ.LIZ[C1679920thz.LIZ().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                return new C1670070tS6(18, 17, 26, 2);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return new C1670070tS6(17, 15, 26, 1);
                    }
                    return null;
                }
                return null;
            }

            @Override // X.InterfaceC1679980ti5
            public final C1679930ti0 LJIILL() {
                if (((Boolean) FeedLargeFontOptTitleAdTag.LIZ.getValue()).booleanValue() && C21620319cc.LIZIZ.LJ()) {
                    int i = C08WZ.LIZ[C1679920thz.LIZ().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                return new C1679930ti0(FeedFontMode.SCALE_130.getValue(), 14);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return new C1679930ti0(FeedFontMode.SCALE_130.getValue(), 13);
                    }
                    return null;
                }
                return null;
            }

            @Override // X.InterfaceC1679980ti5
            public final C816660Vu1 LJIILLIIL() {
                if (((Boolean) FeedLargeFontOptOuterTimestamp.LIZ.getValue()).booleanValue() && C21620319cc.LIZIZ.LJ()) {
                    int i = C08WZ.LIZ[C1679920thz.LIZ().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                return new C816660Vu1(18, null);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return new C816660Vu1(17, null);
                    }
                }
                return null;
            }

            @Override // X.InterfaceC1679980ti5
            public final C08WI LJIIZILJ() {
                if (((Boolean) FeedLargeFontOptLandscapeEntrance.LIZ.getValue()).booleanValue() && C21620319cc.LIZIZ.LJ()) {
                    int i = C08WZ.LIZ[C1679920thz.LIZ().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                return new C08WI(34, 100, 14);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return new C08WI(33, 96, 13);
                    }
                    return null;
                }
                return null;
            }

            @Override // X.InterfaceC1679980ti5
            public final C776860USr LJIJ() {
                if (((Boolean) FeedLargeFontOptInnerTimestamp.LIZ.getValue()).booleanValue() && C21620319cc.LIZIZ.LJ()) {
                    int i = C08WZ.LIZ[C1679920thz.LIZ().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                return new C776860USr(14, 20);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return new C776860USr(13, 18);
                    }
                    return null;
                }
                return null;
            }

            @Override // X.InterfaceC1679980ti5
            public final C095R LJIJI() {
                if (((Boolean) FeedLargeFontOptDanmaku.LIZ.getValue()).booleanValue() && C21620319cc.LIZIZ.LJ()) {
                    int i = C08WZ.LIZ[C1679920thz.LIZ().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                return new C095R(22);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return new C095R(21);
                    }
                    return null;
                }
                return null;
            }

            @Override // X.InterfaceC1679980ti5
            public final C807130Vee LJIJJ() {
                if (((Boolean) FeedLargeFontOptInteraction.LIZ.getValue()).booleanValue() && C21620319cc.LIZIZ.LJ()) {
                    int i = C08WZ.LIZ[C1679920thz.LIZ().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                return new C807130Vee(14, 12);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return new C807130Vee(13, 11);
                    }
                    return null;
                }
                return null;
            }
        };
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IFeedLargeFontService
    public final InterfaceC1679900thx dataService() {
        return new InterfaceC1679900thx() { // from class: X.0thw
            @Override // X.InterfaceC1679900thx
            public final C2036107rY LIZ() {
                boolean z = C1679910thy.LIZ;
                int i = C08X1.LIZ[C1679920thz.LIZ().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            return new C2036107rY(22, 29);
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    return new C2036107rY(20, 26);
                }
                return null;
            }

            @Override // X.InterfaceC1679900thx
            public final C1679960ti3 LIZIZ() {
                boolean z = C1679910thy.LIZ;
                int i = C08X1.LIZ[C1679920thz.LIZ().ordinal()];
                if (i != 1) {
                    if (i != 2 && i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return new C1679960ti3(16, 18, 14, FeedFontMode.SCALE_115.getValue());
                }
                return new C1679960ti3(14, 16, 12, FeedFontMode.SCALE_100.getValue());
            }

            @Override // X.InterfaceC1679900thx
            public final C806302yg LIZLLL() {
                boolean z = C1679910thy.LIZ;
                int i = C08X1.LIZ[C1679920thz.LIZ().ordinal()];
                if (i != 1) {
                    if (i != 2 && i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return new C806302yg(FeedFontMode.SCALE_115.getValue());
                }
                return null;
            }

            @Override // X.InterfaceC1679900thx
            public final C470620IQv LJ() {
                boolean z = C1679910thy.LIZ;
                int i = C08X1.LIZ[C1679920thz.LIZ().ordinal()];
                if (i != 1) {
                    if (i != 2 && i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return new C470620IQv(FeedFontMode.SCALE_115.getValue());
                }
                return null;
            }

            @Override // X.InterfaceC1679900thx
            public final C775900UOz LJFF() {
                boolean z = C1679910thy.LIZ;
                int i = C08X1.LIZ[C1679920thz.LIZ().ordinal()];
                if (i != 1) {
                    if (i != 2 && i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return new C775900UOz(FeedFontMode.SCALE_115.getValue(), 14, 21);
                }
                return new C775900UOz(FeedFontMode.SCALE_100.getValue(), 12, 18);
            }

            @Override // X.InterfaceC1679900thx
            public final C816560Vtr LJIIIIZZ() {
                boolean z = C1679910thy.LIZ;
                int i = C08X1.LIZ[C1679920thz.LIZ().ordinal()];
                if (i != 1) {
                    if (i != 2 && i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return new C816560Vtr(new C816620Vtx(14, 18), new C816620Vtx(17, 22));
                }
                return null;
            }

            @Override // X.InterfaceC1679900thx
            public final C1672000tVD LIZJ() {
                boolean z = C1679910thy.LIZ;
                int i = C08X1.LIZ[C1679920thz.LIZ().ordinal()];
                if (i != 1) {
                    if (i != 2 && i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return new C1672000tVD(new C1672020tVF(14.0f), new C1672010tVE(15.0f), FeedFontMode.SCALE_115.getValue());
                }
                return new C1672000tVD(new C1672020tVF(12.0f), new C1672010tVE(13.0f), FeedFontMode.SCALE_100.getValue());
            }

            @Override // X.InterfaceC1679900thx
            public final C1679870thu LJI() {
                int i;
                if (C1679910thy.LIZ) {
                    i = 0;
                } else {
                    i = -2;
                }
                int i2 = C08X1.LIZ[C1679920thz.LIZ().ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            return new C1679870thu(20, 26, i, new C1679930ti0(FeedFontMode.SCALE_130.getValue(), 16));
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    return new C1679870thu(17, 22, i, new C1679930ti0(FeedFontMode.SCALE_115.getValue(), 14));
                }
                return null;
            }

            /* JADX WARN: Type inference failed for: r7v0, types: [X.0CVZ] */
            /* JADX WARN: Type inference failed for: r7v1, types: [X.0CVZ] */
            /* JADX WARN: Type inference failed for: r8v0, types: [X.0CVZ] */
            /* JADX WARN: Type inference failed for: r8v1, types: [X.0CVZ] */
            /* JADX WARN: Type inference failed for: r9v0, types: [X.0CVZ] */
            /* JADX WARN: Type inference failed for: r9v1, types: [X.0CVZ] */
            @Override // X.InterfaceC1679900thx
            public final C320930CbI LJII() {
                boolean z = C1679910thy.LIZ;
                int i = C08X1.LIZ[C1679920thz.LIZ().ordinal()];
                int i2 = 14;
                if (i != 1) {
                    if (i != 2 && i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return new C320930CbI(1.15f, 23, new Object(16, 20) { // from class: X.0CVZ
                        public final int LIZ;
                        public final Integer LIZIZ;

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (!(obj instanceof C0CVZ)) {
                                return false;
                            }
                            C0CVZ c0cvz = (C0CVZ) obj;
                            return this.LIZ == c0cvz.LIZ && Intrinsics.areEqual(this.LIZIZ, c0cvz.LIZIZ);
                        }

                        public final int hashCode() {
                            int i3 = this.LIZ * 31;
                            Integer num = this.LIZIZ;
                            return i3 + (num == null ? 0 : num.hashCode());
                        }

                        public final String toString() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("AnchorTitleItemUI(textSize=");
                            sb.append(this.LIZ);
                            sb.append(", lineHeight=");
                            sb.append(this.LIZIZ);
                            sb.append(')');
                            return StringBuilderCache.release(sb);
                        }

                        {
                            this.LIZ = i;
                            this.LIZIZ = num;
                        }
                    }, new Object(i2, 18) { // from class: X.0CVZ
                        public final int LIZ;
                        public final Integer LIZIZ;

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (!(obj instanceof C0CVZ)) {
                                return false;
                            }
                            C0CVZ c0cvz = (C0CVZ) obj;
                            return this.LIZ == c0cvz.LIZ && Intrinsics.areEqual(this.LIZIZ, c0cvz.LIZIZ);
                        }

                        public final int hashCode() {
                            int i3 = this.LIZ * 31;
                            Integer num = this.LIZIZ;
                            return i3 + (num == null ? 0 : num.hashCode());
                        }

                        public final String toString() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("AnchorTitleItemUI(textSize=");
                            sb.append(this.LIZ);
                            sb.append(", lineHeight=");
                            sb.append(this.LIZIZ);
                            sb.append(')');
                            return StringBuilderCache.release(sb);
                        }

                        {
                            this.LIZ = i2;
                            this.LIZIZ = num;
                        }
                    }, new Object(13, 16) { // from class: X.0CVZ
                        public final int LIZ;
                        public final Integer LIZIZ;

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (!(obj instanceof C0CVZ)) {
                                return false;
                            }
                            C0CVZ c0cvz = (C0CVZ) obj;
                            return this.LIZ == c0cvz.LIZ && Intrinsics.areEqual(this.LIZIZ, c0cvz.LIZIZ);
                        }

                        public final int hashCode() {
                            int i3 = this.LIZ * 31;
                            Integer num = this.LIZIZ;
                            return i3 + (num == null ? 0 : num.hashCode());
                        }

                        public final String toString() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("AnchorTitleItemUI(textSize=");
                            sb.append(this.LIZ);
                            sb.append(", lineHeight=");
                            sb.append(this.LIZIZ);
                            sb.append(')');
                            return StringBuilderCache.release(sb);
                        }

                        {
                            this.LIZ = i2;
                            this.LIZIZ = num;
                        }
                    }, 50);
                }
                Integer num = null;
                return new C320930CbI(1.0f, 20, new Object(i2, num) { // from class: X.0CVZ
                    public final int LIZ;
                    public final Integer LIZIZ;

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C0CVZ)) {
                            return false;
                        }
                        C0CVZ c0cvz = (C0CVZ) obj;
                        return this.LIZ == c0cvz.LIZ && Intrinsics.areEqual(this.LIZIZ, c0cvz.LIZIZ);
                    }

                    public final int hashCode() {
                        int i3 = this.LIZ * 31;
                        Integer num2 = this.LIZIZ;
                        return i3 + (num2 == null ? 0 : num2.hashCode());
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("AnchorTitleItemUI(textSize=");
                        sb.append(this.LIZ);
                        sb.append(", lineHeight=");
                        sb.append(this.LIZIZ);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    {
                        this.LIZ = i2;
                        this.LIZIZ = num;
                    }
                }, new Object(12, num) { // from class: X.0CVZ
                    public final int LIZ;
                    public final Integer LIZIZ;

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C0CVZ)) {
                            return false;
                        }
                        C0CVZ c0cvz = (C0CVZ) obj;
                        return this.LIZ == c0cvz.LIZ && Intrinsics.areEqual(this.LIZIZ, c0cvz.LIZIZ);
                    }

                    public final int hashCode() {
                        int i3 = this.LIZ * 31;
                        Integer num2 = this.LIZIZ;
                        return i3 + (num2 == null ? 0 : num2.hashCode());
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("AnchorTitleItemUI(textSize=");
                        sb.append(this.LIZ);
                        sb.append(", lineHeight=");
                        sb.append(this.LIZIZ);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    {
                        this.LIZ = i2;
                        this.LIZIZ = num;
                    }
                }, new Object(11, num) { // from class: X.0CVZ
                    public final int LIZ;
                    public final Integer LIZIZ;

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C0CVZ)) {
                            return false;
                        }
                        C0CVZ c0cvz = (C0CVZ) obj;
                        return this.LIZ == c0cvz.LIZ && Intrinsics.areEqual(this.LIZIZ, c0cvz.LIZIZ);
                    }

                    public final int hashCode() {
                        int i3 = this.LIZ * 31;
                        Integer num2 = this.LIZIZ;
                        return i3 + (num2 == null ? 0 : num2.hashCode());
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("AnchorTitleItemUI(textSize=");
                        sb.append(this.LIZ);
                        sb.append(", lineHeight=");
                        sb.append(this.LIZIZ);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    {
                        this.LIZ = i2;
                        this.LIZIZ = num;
                    }
                }, 49);
            }
        };
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IFeedLargeFontService
    public final FeedFontMode LIZIZ() {
        return C1679920thz.LIZ();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IFeedLargeFontService
    public final boolean LJ() {
        Lazy lazy = FeedLargeFontAdaptationV3.LIZ;
        return ((Boolean) FeedLargeFontAdaptationV3.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IFeedLargeFontService
    public final boolean LJI() {
        Lazy lazy = FeedMusicInfoLargeFontAdaptation.LIZ;
        return ((Boolean) FeedMusicInfoLargeFontAdaptation.LIZ.getValue()).booleanValue();
    }

    public static IFeedLargeFontService LJII() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedLargeFontService.class, false);
        if (serviceFromMap != null) {
            return (IFeedLargeFontService) serviceFromMap;
        }
        return LJIIIIZZ();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IFeedLargeFontService
    public final InterfaceC987230bgk LJFF() {
        final float fontScale = FontUserSetting.LJIIIIZZ.getFontScale();
        if (fontScale < 1.0f) {
            if (fontScale <= 0.0f) {
                return FeedFontMode.SCALE_100;
            }
            return new InterfaceC987230bgk(fontScale) { // from class: X.1CXh
                public final float a;

                @Override // X.InterfaceC987230bgk
                public final float getValue() {
                    return this.a;
                }

                {
                    this.a = fontScale;
                }
            };
        }
        return C1679920thz.LIZ();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IFeedLargeFontService
    public final boolean LIZ() {
        if (!((Boolean) FeedLargeFontAdaptationV2.LIZ.getValue()).booleanValue() || (((Boolean) FeedLargeFontAdaptationSmallExp.LIZ.getValue()).booleanValue() && FontUserSetting.LJIIIIZZ.getFontScale() < 1.0f)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IFeedLargeFontService
    public final boolean LIZLLL() {
        if (!((Boolean) FeedLargeFontAdaptation.LIZ.getValue()).booleanValue() || (((Boolean) FeedLargeFontAdaptationSmallExp.LIZ.getValue()).booleanValue() && FontUserSetting.LJIIIIZZ.getFontScale() < 1.0f)) {
            return false;
        }
        return true;
    }
}
