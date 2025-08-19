package com.ss.android.ugc.aweme.profile.tab.locateaweme;

import X.AbstractC1040360d4R;
import X.C098S;
import X.C0HHR;
import X.C10RI;
import X.C10TZ;
import X.C10UV;
import X.C162300d0;
import X.C19287610Rb;
import X.C19288310Ri;
import X.C19290610Sf;
import X.C19290810Sh;
import X.C19291410Sn;
import X.C19348710g6;
import X.C1CY3;
import X.C1CY4;
import X.C1DXD;
import X.C1DXT;
import X.C1DYL;
import X.C1DYW;
import X.C1DZD;
import X.C2262301DZx;
import X.C2262381Da5;
import X.C2262741Daf;
import X.C2262931Day;
import X.C565660M0j;
import X.InterfaceC2262901Dav;
import X.InterfaceC2262951Db0;
import X.InterfaceC2263151DbK;
import X.InterfaceC565670M0k;
import Y.ACListenerS84S0100000_48;
import Y.ASListenerS34S0100000_48;
import Y.AUListenerS230S0100000_48;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.interpolator.EaseCubicInterpolator;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.PostTabFixCompsV2EnterAwemeSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.profile.PostLayoutType;
import com.ss.android.ugc.aweme.profile.event.ProfileMobEvent;
import com.ss.android.ugc.aweme.profile.experiment.PreloadPostLocateExp;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager;
import com.ss.android.ugc.aweme.profile.settings.ProfileLocateAwemeAccessibilityFix;
import com.ss.android.ugc.aweme.profile.tab.adapter.awemelist.widget.FixRatioRoundFrameLayout;
import com.ss.android.ugc.aweme.profile.tab.locateaweme.PostLocateAwemePresenter;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder;
import com.ss.android.ugc.aweme.profile.util.PostTabHolderHelper;
import com.ss.android.ugc.aweme.setting.OtherProfileScrollOptExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class PostLocateAwemePresenter {
    public final C1DZD LIZ;
    public Function0<C19290610Sf> LIZIZ;
    public Aweme LIZJ;
    public String LIZLLL;
    public String LJ;
    public InterfaceC2262951Db0 LJFF;
    public RecyclerView LJI;
    public PostAwemeAdapter LJII;
    public InterfaceC2262901Dav LJIIIIZZ;
    public int LJIIIZ;
    public C2262301DZx LJIIJ;
    public InterfaceC2263151DbK LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public final CoroutineScope LJIILLIIL;
    public int LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public Integer LJIJJLI;
    public VisibleState LJIL;
    public boolean LJJ;
    public boolean LJJI;
    public boolean LJJIFFI;
    public long LJJII;
    public boolean LJJIII;
    public final ACListenerS84S0100000_48 LJJIIJ;
    public long LJJIIJZLJL;
    public final ASListenerS34S0100000_48 LJJIIZ;

    static {
        int i = C162300d0.LIZ;
    }

    public PostLocateAwemePresenter() {
        this(null);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes42.dex */
    public static final class VisibleState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ VisibleState[] $VALUES;
        public static final VisibleState Dismissed;
        public static final VisibleState Hidden;
        public static final VisibleState Visible;

        public static EnumEntries<VisibleState> getEntries() {
            return $ENTRIES;
        }

        public static VisibleState[] values() {
            return (VisibleState[]) $VALUES.clone();
        }

        static {
            VisibleState visibleState = new VisibleState("Visible", 0);
            Visible = visibleState;
            VisibleState visibleState2 = new VisibleState("Hidden", 1);
            Hidden = visibleState2;
            VisibleState visibleState3 = new VisibleState("Dismissed", 2);
            Dismissed = visibleState3;
            VisibleState[] visibleStateArr = {visibleState, visibleState2, visibleState3};
            $VALUES = visibleStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(visibleStateArr);
        }

        public static VisibleState valueOf(String str) {
            return (VisibleState) Enum.valueOf(VisibleState.class, str);
        }

        public VisibleState(String str, int i) {
        }
    }

    public final RecyclerView.ViewHolder LIZJ() {
        RecyclerView recyclerView = this.LJI;
        if (recyclerView != null) {
            return recyclerView.findViewHolderForAdapterPosition(LJIIL());
        }
        return null;
    }

    public final C2262381Da5 LIZLLL() {
        C2262931Day c2262931DayTK0;
        C1DZD c1dzd = this.LIZ;
        if (c1dzd == null || (c2262931DayTK0 = c1dzd.TK0()) == null) {
            return null;
        }
        return c2262931DayTK0.LIZLLL;
    }

    public final void LJIILLIIL() {
        this.LJIL = VisibleState.Hidden;
        InterfaceC2262951Db0 interfaceC2262951Db0LJIIIZ = LJIIIZ();
        if (interfaceC2262951Db0LJIIIZ != null) {
            interfaceC2262951Db0LJIIIZ.je0(false);
        }
    }

    public final Aweme LJ() {
        Aweme aweme;
        if (PostTabFixCompsV2EnterAwemeSettings.LIZ()) {
            return this.LIZJ;
        }
        Aweme aweme2 = this.LIZJ;
        C2262381Da5 c2262381Da5LIZLLL = LIZLLL();
        if (c2262381Da5LIZLLL != null) {
            aweme = c2262381Da5LIZLLL.LJII;
        } else {
            aweme = null;
        }
        return (Aweme) LJJIIZI(aweme2, aweme);
    }

    public final Fragment LJFF() {
        if (LJIJ(this)) {
            InterfaceC2263151DbK interfaceC2263151DbK = this.LJIIJJI;
            if (interfaceC2263151DbK != null) {
                return interfaceC2263151DbK.getFragment();
            }
            return null;
        }
        return this.LJIIJ;
    }

    public final int LJI() {
        int i;
        Integer numValueOf = Integer.valueOf(this.LJIIIZ);
        C2262381Da5 c2262381Da5LIZLLL = LIZLLL();
        if (c2262381Da5LIZLLL != null) {
            i = c2262381Da5LIZLLL.LJJIZ;
        } else {
            i = -1;
        }
        return ((Number) LJJIIZI(numValueOf, Integer.valueOf(i))).intValue();
    }

    public final String LJII() {
        String str;
        String str2 = this.LIZLLL;
        C2262381Da5 c2262381Da5LIZLLL = LIZLLL();
        if (c2262381Da5LIZLLL != null) {
            str = c2262381Da5LIZLLL.LJJJI;
        } else {
            str = null;
        }
        return (String) LJJIIZI(str2, str);
    }

    public final String LJIIIIZZ() {
        String str;
        String str2 = this.LJ;
        C2262381Da5 c2262381Da5LIZLLL = LIZLLL();
        if (c2262381Da5LIZLLL != null) {
            str = c2262381Da5LIZLLL.LJJJ;
        } else {
            str = null;
        }
        return (String) LJJIIZI(str2, str);
    }

    public final InterfaceC2262951Db0 LJIIIZ() {
        InterfaceC565670M0k interfaceC565670M0kLIZIZ;
        C565660M0j c565660M0jGw;
        InterfaceC2262951Db0 interfaceC2262951Db0 = this.LJFF;
        C1DZD c1dzd = this.LIZ;
        if (c1dzd != null && (c565660M0jGw = c1dzd.gw()) != null) {
            interfaceC565670M0kLIZIZ = c565660M0jGw.LIZIZ(InterfaceC2262951Db0.class);
        } else {
            interfaceC565670M0kLIZIZ = null;
        }
        return (InterfaceC2262951Db0) LJJIIZI(interfaceC2262951Db0, interfaceC565670M0kLIZIZ);
    }

    public final String LJIIJJI() {
        String aid;
        VideoHighLightIds videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ(LJ());
        if (videoHighLightIdsLIZ != null) {
            return videoHighLightIdsLIZ.getParentAid();
        }
        Aweme awemeLJ = LJ();
        if (awemeLJ == null || (aid = awemeLJ.getAid()) == null) {
            return LJII();
        }
        return aid;
    }

    public final AbsPostAwemeModel LJIILIIL() {
        if (LJIJ(this)) {
            C1DZD c1dzd = this.LIZ;
            if (c1dzd != null) {
                return c1dzd.oT();
            }
            return null;
        }
        C2262301DZx c2262301DZx = this.LJIIJ;
        if (c2262301DZx != null) {
            return c2262301DZx.v.a;
        }
        return null;
    }

    public final String LJIILJJIL() {
        C19290610Sf c19290610SfInvoke;
        Function0<C19290610Sf> function0 = this.LIZIZ;
        if (function0 != null && (c19290610SfInvoke = function0.invoke()) != null) {
            return c19290610SfInvoke.LJIIJJI;
        }
        return null;
    }

    public final void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocateAweme dismissLocateBtn visibleState:");
        sb.append(this.LJIL);
        ALog.d("LocateAwemePresenter", StringBuilderCache.release(sb));
        this.LJIL = VisibleState.Dismissed;
        InterfaceC2262951Db0 interfaceC2262951Db0LJIIIZ = LJIIIZ();
        if (interfaceC2262951Db0LJIIIZ != null) {
            interfaceC2262951Db0LJIIIZ.je0(false);
        }
    }

    public final int LJIIL() {
        PostAwemeAdapter postAwemeAdapter;
        if (OtherProfileScrollOptExperiment.isOptOpened && LJI() == -1 && !TextUtils.isEmpty(LJIIJJI()) && (postAwemeAdapter = this.LJII) != null && postAwemeAdapter.mItems != null) {
            LJJIIJ(LIZIZ(LJIIJJI()));
        }
        int iLLLZL = 0;
        if (LJI() < 0) {
            return 0;
        }
        int iLJI = LJI();
        PostAwemeAdapter postAwemeAdapter2 = this.LJII;
        if (postAwemeAdapter2 != null) {
            iLLLZL = postAwemeAdapter2.LLLZL();
        }
        return iLLLZL + iLJI;
    }

    public final String LJIILL() {
        C2262931Day c2262931DayTK0;
        C2262741Daf c2262741Daf;
        if (LJIJ(this)) {
            C1DZD c1dzd = this.LIZ;
            if (c1dzd == null || (c2262931DayTK0 = c1dzd.TK0()) == null || (c2262741Daf = c2262931DayTK0.LIZIZ) == null) {
                return null;
            }
            return c2262741Daf.LIZIZ;
        }
        C2262301DZx c2262301DZx = this.LJIIJ;
        if (c2262301DZx == null) {
            return null;
        }
        return c2262301DZx.s.LIZIZ;
    }

    public final void LJIL() throws JSONException {
        if (this.LJIILL) {
            boolean zLJIIZILJ = LJIIZILJ(1.0f);
            this.LJIILJJIL = zLJIIZILJ;
            if (zLJIIZILJ) {
                LJJIII(true);
                LJJIIJZLJL(this.LJI);
            }
            boolean z = this.LJIILJJIL;
            if (!this.LJIJ && this.LJIL != VisibleState.Dismissed) {
                if (z) {
                    LJIILLIIL();
                } else {
                    LJJIIZ();
                }
            }
            LJJIJ(!OtherProfileScrollOptExperiment.isOptOpened);
        }
    }

    public final void LJJ() throws JSONException {
        if (!this.LJIJ && this.LJIILL) {
            if (this.LJIL != VisibleState.Dismissed) {
                if (!this.LJIILJJIL) {
                    LJJIIZ();
                }
                LJJIJ(false);
            }
            InterfaceC2262951Db0 interfaceC2262951Db0LJIIIZ = LJIIIZ();
            if (interfaceC2262951Db0LJIIIZ != null) {
                interfaceC2262951Db0LJIIIZ.setOnClickListener(this.LJJIIJ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long LJIIJ() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.LJ()
            com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds r0 = com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt.LIZ(r0)
            if (r0 == 0) goto L13
            long r2 = r0.getParentCreateTime()
        Le:
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r2 = r2 * r0
            return r2
        L13:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.LJ()
            if (r0 != 0) goto L42
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r1 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            java.lang.String r0 = r4.LJII()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.getAwemeById(r0)
            if (r0 != 0) goto L42
            boolean r0 = LJIJ(r4)
            if (r0 == 0) goto L36
            X.1Da5 r0 = r4.LIZLLL()
            if (r0 == 0) goto L3f
            long r2 = r0.LJJIJIIJI
            goto Le
        L36:
            X.1DZx r0 = r4.LJIIJ
            if (r0 == 0) goto L3f
            X.1Da5 r0 = r0.u
            long r2 = r0.LJJIJIIJI
            goto Le
        L3f:
            r2 = -1
            goto Le
        L42:
            long r2 = r0.getCreateTime()
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.locateaweme.PostLocateAwemePresenter.LJIIJ():long");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b9 A[Catch: Exception -> 0x00f3, TryCatch #0 {Exception -> 0x00f3, blocks: (B:2:0x0000, B:4:0x000e, B:6:0x0014, B:8:0x001b, B:9:0x0026, B:11:0x002c, B:13:0x0035, B:14:0x0039, B:16:0x0044, B:18:0x005f, B:20:0x0065, B:21:0x0069, B:23:0x006d, B:27:0x0077, B:29:0x007b, B:31:0x0081, B:33:0x0085, B:34:0x0089, B:36:0x008f, B:44:0x00a3, B:45:0x00ae, B:48:0x00b5, B:50:0x00b9, B:51:0x00bd, B:53:0x00ca, B:56:0x00d8, B:60:0x00e4, B:61:0x00eb, B:59:0x00dc, B:55:0x00d1, B:39:0x0098, B:17:0x005a), top: B:66:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ca A[Catch: Exception -> 0x00f3, TryCatch #0 {Exception -> 0x00f3, blocks: (B:2:0x0000, B:4:0x000e, B:6:0x0014, B:8:0x001b, B:9:0x0026, B:11:0x002c, B:13:0x0035, B:14:0x0039, B:16:0x0044, B:18:0x005f, B:20:0x0065, B:21:0x0069, B:23:0x006d, B:27:0x0077, B:29:0x007b, B:31:0x0081, B:33:0x0085, B:34:0x0089, B:36:0x008f, B:44:0x00a3, B:45:0x00ae, B:48:0x00b5, B:50:0x00b9, B:51:0x00bd, B:53:0x00ca, B:56:0x00d8, B:60:0x00e4, B:61:0x00eb, B:59:0x00dc, B:55:0x00d1, B:39:0x0098, B:17:0x005a), top: B:66:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d1 A[Catch: Exception -> 0x00f3, TryCatch #0 {Exception -> 0x00f3, blocks: (B:2:0x0000, B:4:0x000e, B:6:0x0014, B:8:0x001b, B:9:0x0026, B:11:0x002c, B:13:0x0035, B:14:0x0039, B:16:0x0044, B:18:0x005f, B:20:0x0065, B:21:0x0069, B:23:0x006d, B:27:0x0077, B:29:0x007b, B:31:0x0081, B:33:0x0085, B:34:0x0089, B:36:0x008f, B:44:0x00a3, B:45:0x00ae, B:48:0x00b5, B:50:0x00b9, B:51:0x00bd, B:53:0x00ca, B:56:0x00d8, B:60:0x00e4, B:61:0x00eb, B:59:0x00dc, B:55:0x00d1, B:39:0x0098, B:17:0x005a), top: B:66:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00dc A[Catch: Exception -> 0x00f3, TryCatch #0 {Exception -> 0x00f3, blocks: (B:2:0x0000, B:4:0x000e, B:6:0x0014, B:8:0x001b, B:9:0x0026, B:11:0x002c, B:13:0x0035, B:14:0x0039, B:16:0x0044, B:18:0x005f, B:20:0x0065, B:21:0x0069, B:23:0x006d, B:27:0x0077, B:29:0x007b, B:31:0x0081, B:33:0x0085, B:34:0x0089, B:36:0x008f, B:44:0x00a3, B:45:0x00ae, B:48:0x00b5, B:50:0x00b9, B:51:0x00bd, B:53:0x00ca, B:56:0x00d8, B:60:0x00e4, B:61:0x00eb, B:59:0x00dc, B:55:0x00d1, B:39:0x0098, B:17:0x005a), top: B:66:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI() {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.locateaweme.PostLocateAwemePresenter.LJJI():void");
    }

    public final void LJJIIZ() throws JSONException {
        long totalFavorited;
        int followingCount;
        int awemeCount;
        C19290610Sf c19290610SfInvoke;
        User user;
        C19290610Sf c19290610SfInvoke2;
        C19290610Sf c19290610SfInvoke3;
        User user2;
        C19290610Sf c19290610SfInvoke4;
        User user3;
        InterfaceC2262951Db0 interfaceC2262951Db0LJIIIZ = LJIIIZ();
        if (interfaceC2262951Db0LJIIIZ != null && !interfaceC2262951Db0LJIIIZ.x8() && !this.LJJ) {
            this.LJJ = true;
            User user4 = null;
            jSONObject = null;
            JSONObject jSONObject = null;
            user4 = null;
            if (TextUtils.equals("related_video", LJIIIIZZ())) {
                HashMap map = new HashMap();
                map.put("enter_from", "others_homepage");
                map.put("to_user_id", LJIILL());
                map.put("area", "bubble");
                ProfileMobEvent.Name name = ProfileMobEvent.Name.search_related_anchor_show;
                if (LJIJ(this)) {
                    C2262381Da5 c2262381Da5LIZLLL = LIZLLL();
                    if (c2262381Da5LIZLLL != null) {
                        jSONObject = c2262381Da5LIZLLL.LJIILJJIL;
                    }
                } else {
                    C2262301DZx c2262301DZx = this.LJIIJ;
                    if (c2262301DZx != null) {
                        jSONObject = c2262301DZx.u.LJIILJJIL;
                    }
                }
                ProfileMobEvent.LIZJ(name, map, jSONObject);
            } else {
                String strLJIILL = LJIILL();
                String strLJIILJJIL = LJIILJJIL();
                int iLJI = LJI();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("enter_from", "others_homepage");
                if (strLJIILL == null) {
                    strLJIILL = "empty";
                }
                jSONObject2.put("to_user_id", strLJIILL);
                if (strLJIILJJIL == null) {
                    strLJIILJJIL = "empty";
                }
                jSONObject2.put("previous_page", strLJIILJJIL);
                jSONObject2.put("index", iLJI);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("play_history_anchor_show", jSONObject2, "com.ss.android.ugc.aweme.profile.tab.util.PostLocateMobHelper", "com.ss.android.ugc.aweme.profile.tab.util.PostLocateMobHelper", "mobLocateBtnShow", "(Ljava/lang/String;Ljava/lang/String;I)V", "0");
                if (PostLocatePreLoadKevaUtil.LIZ() && this.LJIIL && LJI() < 0 && PreloadPostLocateExp.LIZ()) {
                    PreloadPostLocateExp.LIZIZ("开始调用预加载服务，开始预加载判断流程");
                    try {
                        SmartService service = SmartServiceManager.Companion.instance().getService("smart_post_locate_preload");
                        if (service != null && service.enable()) {
                            SmartInputData smartInputData = new SmartInputData(0, 1, null);
                            Function0<C19290610Sf> function0 = this.LIZIZ;
                            if (function0 != null && (c19290610SfInvoke4 = function0.invoke()) != null && (user3 = c19290610SfInvoke4.LJIIIIZZ) != null) {
                                totalFavorited = user3.getTotalFavorited();
                            } else {
                                totalFavorited = 0;
                            }
                            Function0<C19290610Sf> function02 = this.LIZIZ;
                            if (function02 != null && (c19290610SfInvoke3 = function02.invoke()) != null && (user2 = c19290610SfInvoke3.LJIIIIZZ) != null) {
                                followingCount = user2.getFollowingCount();
                            } else {
                                followingCount = 0;
                            }
                            Function0<C19290610Sf> function03 = this.LIZIZ;
                            if (function03 != null && (c19290610SfInvoke2 = function03.invoke()) != null) {
                                user4 = c19290610SfInvoke2.LJIIIIZZ;
                            }
                            int iLJIIIZ = C10RI.LJIIIZ(user4);
                            Function0<C19290610Sf> function04 = this.LIZIZ;
                            if (function04 != null && (c19290610SfInvoke = function04.invoke()) != null && (user = c19290610SfInvoke.LJIIIIZZ) != null) {
                                awemeCount = user.getAwemeCount();
                            } else {
                                awemeCount = 0;
                            }
                            Map<String, Object> mapImportantMap = smartInputData.importantMap();
                            Map<? extends String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("dig_num", Long.valueOf(totalFavorited)), TuplesKt.to("following_num", Integer.valueOf(followingCount)), TuplesKt.to("fans_num", Integer.valueOf(iLJIIIZ)), TuplesKt.to("author_works_count", Integer.valueOf(awemeCount)));
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("预加载模型特真值：喜欢数量=");
                            sb.append(totalFavorited);
                            sb.append(" 关注数量=");
                            sb.append(followingCount);
                            sb.append(" 粉丝数量=");
                            sb.append(iLJIIIZ);
                            sb.append(" 作品数量=");
                            sb.append(awemeCount);
                            PreloadPostLocateExp.LIZIZ(StringBuilderCache.release(sb));
                            mapImportantMap.putAll(mapMapOf);
                            service.LJIIJJI(0L, smartInputData, new SmartService.Callback() { // from class: X.1DaV
                                @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                                public final void onSmartResult(SmartOutputData smartOutputData) {
                                    float fFloatValue;
                                    float fFloatValue2;
                                    Float f;
                                    PreloadPostLocateExp.LIZIZ("开始加载预测服务");
                                    Boolean boolValueOf = null;
                                    if (smartOutputData != null && smartOutputData.success()) {
                                        this.LIZ.LJJI = true;
                                        Float value = smartOutputData.getValue();
                                        if (value != null) {
                                            fFloatValue = value.floatValue();
                                        } else {
                                            fFloatValue = -1.0f;
                                        }
                                        Object extData = smartOutputData.getExtData("threshold");
                                        if ((extData instanceof Float) && (f = (Float) extData) != null) {
                                            fFloatValue2 = f.floatValue();
                                        } else {
                                            fFloatValue2 = 0.5f;
                                        }
                                        if (fFloatValue >= fFloatValue2) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("预测成功 score=");
                                            sb2.append(fFloatValue);
                                            sb2.append("开始预加载, threshold =");
                                            sb2.append(fFloatValue2);
                                            PreloadPostLocateExp.LIZIZ(StringBuilderCache.release(sb2));
                                            PostLocateAwemePresenter postLocateAwemePresenter = this.LIZ;
                                            String strLJIIJJI = postLocateAwemePresenter.LJIIJJI();
                                            long jLJIIJ = this.LIZ.LJIIJ();
                                            if (postLocateAwemePresenter.LJIIL && postLocateAwemePresenter.LJI() < 0) {
                                                if (PostLocateAwemePresenter.LJIJ(postLocateAwemePresenter)) {
                                                    InterfaceC2263151DbK interfaceC2263151DbK = postLocateAwemePresenter.LJIIJJI;
                                                    if (interfaceC2263151DbK != null) {
                                                        interfaceC2263151DbK.LIZLLL(jLJIIJ, strLJIIJJI, true);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                C2262301DZx c2262301DZx2 = postLocateAwemePresenter.LJIIJ;
                                                if (c2262301DZx2 == null) {
                                                    return;
                                                }
                                                c2262301DZx2.NV(jLJIIJ, strLJIIJJI, true);
                                                return;
                                            }
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("不发起预加载网络请求，目标可能不存在或者已经在列表中了。目标是否存在=");
                                            sb3.append(postLocateAwemePresenter.LJIIL);
                                            sb3.append(" 目标在列表中的位置=");
                                            sb3.append(postLocateAwemePresenter.LJI());
                                            PreloadPostLocateExp.LIZIZ(StringBuilderCache.release(sb3));
                                            return;
                                        }
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("预测不能命中 score=");
                                        sb4.append(fFloatValue);
                                        sb4.append("，threshold =");
                                        sb4.append(fFloatValue2);
                                        PreloadPostLocateExp.LIZIZ(StringBuilderCache.release(sb4));
                                        return;
                                    }
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("模型预测出现问题 success=");
                                    if (smartOutputData != null) {
                                        boolValueOf = Boolean.valueOf(smartOutputData.success());
                                    }
                                    sb5.append(boolValueOf);
                                    PreloadPostLocateExp.LIZIZ(StringBuilderCache.release(sb5));
                                }
                            });
                        } else {
                            PreloadPostLocateExp.LIZIZ("服务加载失败！");
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.tab.loc26.pos9", "trpreloc3d", "java/lang/Throwable", ProfileManager.VERSION);
                        C10RI.LIZIZ(th);
                    }
                } else {
                    Lazy lazy = PreloadPostLocateExp.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("不尝试启动预加载流程。是否有过请求=");
                    sb2.append(PostLocatePreLoadKevaUtil.LIZ());
                    sb2.append(" hasLocateAweme=");
                    sb2.append(this.LJIIL);
                    sb2.append(" indexInList=");
                    sb2.append(LJI());
                    sb2.append(' ');
                    PreloadPostLocateExp.LIZIZ(StringBuilderCache.release(sb2));
                }
            }
        }
        this.LJIL = VisibleState.Visible;
        InterfaceC2262951Db0 interfaceC2262951Db0LJIIIZ2 = LJIIIZ();
        if (interfaceC2262951Db0LJIIIZ2 != null) {
            interfaceC2262951Db0LJIIIZ2.je0(true);
        }
    }

    public static boolean LJIJ(PostLocateAwemePresenter postLocateAwemePresenter) {
        C1DZD c1dzd = postLocateAwemePresenter.LIZ;
        if (c1dzd == null || !c1dzd.SM0(false)) {
            return false;
        }
        return true;
    }

    public final void LJJIIJ(int i) {
        this.LJIIIZ = i;
        C2262381Da5 c2262381Da5LIZLLL = LIZLLL();
        if (c2262381Da5LIZLLL != null) {
            c2262381Da5LIZLLL.LJJIZ = i;
        }
    }

    public PostLocateAwemePresenter(C1DZD c1dzd) {
        this.LIZ = c1dzd;
        this.LJIIIZ = -1;
        this.LJIILLIIL = CoroutineScopeKt.MainScope();
        this.LJIL = VisibleState.Dismissed;
        this.LJJII = -1L;
        this.LJJIIJ = new ACListenerS84S0100000_48(this, 23);
        this.LJJIIJZLJL = -1L;
        this.LJJIIZ = new ASListenerS34S0100000_48(this, 3);
    }

    public final int LIZIZ(String str) {
        PostAwemeAdapter postAwemeAdapter;
        List<T> list;
        if (str != null && (postAwemeAdapter = this.LJII) != null && (list = postAwemeAdapter.mItems) != 0) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (TextUtils.equals(str, ((Aweme) list.get(i)).getAid())) {
                    return i;
                }
            }
        }
        return -1;
    }

    public final boolean LJIIZILJ(float f) {
        RecyclerView.ViewHolder viewHolderLIZJ;
        if (LJI() < 0 || (viewHolderLIZJ = LIZJ()) == null) {
            return false;
        }
        boolean globalVisibleRect = viewHolderLIZJ.itemView.getGlobalVisibleRect(new Rect());
        View itemView = viewHolderLIZJ.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        if (!globalVisibleRect || r3.height() < itemView.getHeight() * f) {
            return false;
        }
        return true;
    }

    public final void LJIJI(Exception exc) {
        Fragment fragmentLJFF;
        FragmentActivity fragmentActivityRequireActivity;
        if ((exc instanceof ApiServerException) && (fragmentLJFF = LJFF()) != null && fragmentLJFF.getUserVisibleHint()) {
            Fragment fragmentLJFF2 = LJFF();
            if (fragmentLJFF2 != null) {
                fragmentActivityRequireActivity = fragmentLJFF2.requireActivity();
            } else {
                fragmentActivityRequireActivity = null;
            }
            DmtToast.makeNeutralToast(fragmentActivityRequireActivity, ((ApiServerException) exc).getErrorMsg()).show();
            LIZ();
        }
    }

    public final void LJIJJ(boolean z) throws JSONException {
        if (this.LJIJ) {
            return;
        }
        this.LJIILL = z;
        if (z) {
            if (this.LJIL == VisibleState.Hidden) {
                if (!this.LJIILJJIL) {
                    LJJIIZ();
                }
                LJJIJ(false);
            }
            InterfaceC2262951Db0 interfaceC2262951Db0LJIIIZ = LJIIIZ();
            if (interfaceC2262951Db0LJIIIZ != null) {
                interfaceC2262951Db0LJIIIZ.setOnClickListener(this.LJJIIJ);
                return;
            }
            return;
        }
        if (this.LJIL != VisibleState.Visible) {
            return;
        }
        LJIILLIIL();
    }

    public final void LJIJJLI(boolean z) {
        InterfaceC2262951Db0 interfaceC2262951Db0LJIIIZ;
        if (this.LJIJJ == z) {
            return;
        }
        this.LJIJJ = z;
        if (z) {
            Integer num = this.LJIJJLI;
            if (num != null && num.intValue() == R.string.__res_0x7f116f51 && (interfaceC2262951Db0LJIIIZ = LJIIIZ()) != null) {
                interfaceC2262951Db0LJIIIZ.s71(R.string.__res_0x7f116ff2);
                return;
            }
            return;
        }
        Integer num2 = this.LJIJJLI;
        if (num2 == null) {
            return;
        }
        int iIntValue = num2.intValue();
        InterfaceC2262951Db0 interfaceC2262951Db0LJIIIZ2 = LJIIIZ();
        if (interfaceC2262951Db0LJIIIZ2 == null) {
            return;
        }
        interfaceC2262951Db0LJIIIZ2.s71(iIntValue);
    }

    public final void LJJII(Aweme aweme) {
        boolean z = false;
        if (LJIJ(this) && !PostTabFixCompsV2EnterAwemeSettings.LIZ()) {
            if (!Intrinsics.areEqual(this.LIZJ, aweme) && IPadMultiScreenDelegate.INSTANCE.LIZ()) {
                LJJIIJ(LIZIZ(LJIIJJI()));
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(this.LIZJ, aweme) && IPadMultiScreenDelegate.INSTANCE.LIZ()) {
            z = true;
        }
        this.LIZJ = aweme;
        if (z) {
            LJJIIJ(LIZIZ(LJIIJJI()));
        }
    }

    public final void LJJIII(boolean z) {
        String groupIdForMob;
        if (!this.LJIILIIL && z) {
            HashMap map = new HashMap();
            if (!TextUtils.equals("related_video", LJIIIIZZ())) {
                map.put("enter_from", "others_homepage");
                map.put("to_user_id", LJIILL());
                Aweme awemeLJ = LJ();
                if (awemeLJ != null) {
                    groupIdForMob = awemeLJ.getGroupIdForMob();
                } else {
                    groupIdForMob = null;
                }
                map.put("group_id", groupIdForMob);
                map.put("group_index", String.valueOf(LJI()));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("play_history_mask_show", map, "com.ss.android.ugc.aweme.profile.tab.locateaweme.PostLocateAwemePresenter", "com.ss.android.ugc.aweme.profile.tab.locateaweme.PostLocateAwemePresenter", "enterAwemeCoverShowMob", "()V", "0");
            }
        }
        this.LJIILIIL = z;
    }

    public final void LJJIJIIJI(C19348710g6 c19348710g6) {
        String str;
        String str2;
        C2262931Day c2262931DayTK0;
        C1DZD c1dzd = this.LIZ;
        if (c1dzd != null && (c2262931DayTK0 = c1dzd.TK0()) != null) {
            c2262931DayTK0.LIZ = c19348710g6;
        }
        if (c19348710g6 != null) {
            str = c19348710g6.LJLJJI;
        } else {
            str = null;
        }
        this.LJ = str;
        C2262381Da5 c2262381Da5LIZLLL = LIZLLL();
        if (c2262381Da5LIZLLL != null) {
            c2262381Da5LIZLLL.LJJJ = str;
        }
        if (c19348710g6 != null) {
            str2 = c19348710g6.LJLJI;
        } else {
            str2 = null;
        }
        this.LIZLLL = str2;
        C2262381Da5 c2262381Da5LIZLLL2 = LIZLLL();
        if (c2262381Da5LIZLLL2 != null) {
            c2262381Da5LIZLLL2.LJJJI = str2;
        }
        String strLJII = LJII();
        if (strLJII != null && strLJII.length() != 0 && Intrinsics.areEqual(LJIIIIZZ(), "related_video")) {
            this.LJIJJLI = null;
            InterfaceC2262951Db0 interfaceC2262951Db0LJIIIZ = LJIIIZ();
            if (interfaceC2262951Db0LJIIIZ != null) {
                interfaceC2262951Db0LJIIIZ.s71(R.string.__res_0x7f117547);
                return;
            }
            return;
        }
        this.LJIJJLI = Integer.valueOf(R.string.__res_0x7f116f51);
        if (this.LJIJJ) {
            InterfaceC2262951Db0 interfaceC2262951Db0LJIIIZ2 = LJIIIZ();
            if (interfaceC2262951Db0LJIIIZ2 == null) {
                return;
            }
            interfaceC2262951Db0LJIIIZ2.s71(R.string.__res_0x7f116ff2);
            return;
        }
        InterfaceC2262951Db0 interfaceC2262951Db0LJIIIZ3 = LJIIIZ();
        if (interfaceC2262951Db0LJIIIZ3 == null) {
            return;
        }
        interfaceC2262951Db0LJIIIZ3.s71(R.string.__res_0x7f116f51);
    }

    public final void LJJIJ(boolean z) {
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        int[] iArrA5;
        int height;
        int i;
        if (this.LJIL == VisibleState.Dismissed) {
            return;
        }
        int i2 = 0;
        if (LJI() >= 0) {
            RecyclerView.ViewHolder viewHolderLIZJ = LIZJ();
            if (viewHolderLIZJ != null) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewHolderLIZJ.itemView, iArr);
                InterfaceC2262951Db0 interfaceC2262951Db0LJIIIZ = LJIIIZ();
                if (interfaceC2262951Db0LJIIIZ == null || (iArrA5 = interfaceC2262951Db0LJIIIZ.a5()) == null) {
                    iArrA5 = new int[2];
                }
                InterfaceC2262951Db0 interfaceC2262951Db0LJIIIZ2 = LJIIIZ();
                if (interfaceC2262951Db0LJIIIZ2 != null) {
                    height = interfaceC2262951Db0LJIIIZ2.getHeight();
                } else {
                    height = 0;
                }
                if (iArr[1] + (viewHolderLIZJ.itemView.getHeight() / 2) > iArrA5[1] + (height / 2)) {
                    i = 0;
                } else {
                    i = 1;
                }
                InterfaceC2262951Db0 interfaceC2262951Db0LJIIIZ3 = LJIIIZ();
                if (interfaceC2262951Db0LJIIIZ3 != null) {
                    interfaceC2262951Db0LJIIIZ3.Pd0(i, z);
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
            }
            InterfaceC2262901Dav interfaceC2262901Dav = this.LJIIIIZZ;
            if (interfaceC2262901Dav != null) {
                iFindFirstVisibleItemPosition = interfaceC2262901Dav.findFirstVisibleItemPosition();
            } else {
                iFindFirstVisibleItemPosition = 0;
            }
            InterfaceC2262901Dav interfaceC2262901Dav2 = this.LJIIIIZZ;
            if (interfaceC2262901Dav2 != null) {
                iFindLastVisibleItemPosition = interfaceC2262901Dav2.findLastVisibleItemPosition();
            } else {
                iFindLastVisibleItemPosition = 0;
            }
            int iLJIIL = LJIIL();
            if (iFindFirstVisibleItemPosition >= iLJIIL) {
                i2 = 1;
            } else if (iFindLastVisibleItemPosition > iLJIIL) {
                return;
            }
            InterfaceC2262951Db0 interfaceC2262951Db0LJIIIZ4 = LJIIIZ();
            if (interfaceC2262951Db0LJIIIZ4 != null) {
                interfaceC2262951Db0LJIIIZ4.Pd0(i2, z);
                return;
            }
            return;
        }
        InterfaceC2262951Db0 interfaceC2262951Db0LJIIIZ5 = LJIIIZ();
        if (interfaceC2262951Db0LJIIIZ5 == null) {
            return;
        }
        interfaceC2262951Db0LJIIIZ5.Pd0(0, z);
    }

    public final void LJJIFFI(int i) throws JSONException {
        int iComputeVerticalScrollOffset;
        C2262301DZx c2262301DZx;
        C10UV c10uv;
        PostAwemeModel postAwemeModel;
        C10UV c10uv2;
        C10UV c10uv3;
        RecyclerView recyclerView;
        int iPl;
        FeedItemList feedItemList;
        C2262301DZx c2262301DZx2;
        C10UV c10uv4;
        PostAwemeModel postAwemeModel2;
        C10UV c10uv5;
        RecyclerView recyclerView2;
        C10UV c10uv6;
        C10UV c10uv7;
        int iComputeVerticalScrollOffset2;
        InterfaceC2263151DbK interfaceC2263151DbK;
        RecyclerView recyclerView3;
        int iLIZJ;
        FeedItemList data;
        InterfaceC2263151DbK interfaceC2263151DbK2;
        RecyclerView recyclerView4;
        FeedItemList feedItemList2 = null;
        Boolean boolValueOf = null;
        FeedItemList data2 = null;
        Boolean boolValueOf2 = null;
        feedItemList2 = null;
        if (LJIJ(this)) {
            InterfaceC2263151DbK interfaceC2263151DbK3 = this.LJIIJJI;
            if (interfaceC2263151DbK3 != null) {
                interfaceC2263151DbK3.LIZIZ();
            }
            if (i >= 0) {
                InterfaceC2263151DbK interfaceC2263151DbK4 = this.LJIIJJI;
                if (interfaceC2263151DbK4 != null) {
                    iLIZJ = interfaceC2263151DbK4.LIZJ(i);
                } else {
                    iLIZJ = 0;
                }
                int i2 = i - iLIZJ;
                if (iLIZJ != 0) {
                    if (i2 == 0 || ((recyclerView4 = this.LJI) != null && !recyclerView4.canScrollVertically(1))) {
                        InterfaceC2263151DbK interfaceC2263151DbK5 = this.LJIIJJI;
                        if (interfaceC2263151DbK5 != null) {
                            interfaceC2263151DbK5.LIZ(iLIZJ);
                        }
                    } else {
                        InterfaceC2263151DbK interfaceC2263151DbK6 = this.LJIIJJI;
                        if (interfaceC2263151DbK6 != null) {
                            interfaceC2263151DbK6.LJ(iLIZJ);
                        }
                    }
                }
                AbsPostAwemeModel absPostAwemeModelLJIILIIL = LJIILIIL();
                if (absPostAwemeModelLJIILIIL != null) {
                    data = absPostAwemeModelLJIILIIL.getData();
                } else {
                    data = null;
                }
                if (i2 != 0 && data != null && data.getLocateFrom() != 0 && data.isForwardHasMore() && (interfaceC2263151DbK2 = this.LJIIJJI) != null) {
                    interfaceC2263151DbK2.LJFF();
                }
                InterfaceC2262901Dav interfaceC2262901Dav = this.LJIIIIZZ;
                if (interfaceC2262901Dav != null) {
                    boolValueOf = Boolean.valueOf(interfaceC2262901Dav.LIZLLL());
                }
                if (C098S.LIZIZ(boolValueOf)) {
                    RecyclerView recyclerView5 = this.LJI;
                    if (recyclerView5 != null) {
                        recyclerView5.smoothScrollToPosition(LJI());
                    }
                } else {
                    RecyclerView recyclerView6 = this.LJI;
                    if (recyclerView6 != null) {
                        recyclerView6.smoothScrollBy(0, i2);
                    }
                }
                RecyclerView recyclerView7 = this.LJI;
                if (recyclerView7 != null && !recyclerView7.canScrollVertically(1) && i2 == i) {
                    LJJIIJZLJL(this.LJI);
                    return;
                }
                return;
            }
            RecyclerView recyclerView8 = this.LJI;
            if (recyclerView8 != null) {
                iComputeVerticalScrollOffset2 = recyclerView8.computeVerticalScrollOffset();
            } else {
                iComputeVerticalScrollOffset2 = 0;
            }
            int iMax = Math.max(-iComputeVerticalScrollOffset2, i);
            int i3 = i + iComputeVerticalScrollOffset2;
            if (iMax != 0 && (recyclerView3 = this.LJI) != null) {
                recyclerView3.smoothScrollBy(0, iMax);
            }
            if (i3 != 0) {
                if (iMax == 0) {
                    InterfaceC2263151DbK interfaceC2263151DbK7 = this.LJIIJJI;
                    if (interfaceC2263151DbK7 != null) {
                        interfaceC2263151DbK7.LIZ(i3);
                    }
                } else {
                    InterfaceC2263151DbK interfaceC2263151DbK8 = this.LJIIJJI;
                    if (interfaceC2263151DbK8 != null) {
                        interfaceC2263151DbK8.LJ(i3);
                    }
                }
            }
            AbsPostAwemeModel absPostAwemeModelLJIILIIL2 = LJIILIIL();
            if (absPostAwemeModelLJIILIIL2 != null) {
                data2 = absPostAwemeModelLJIILIIL2.getData();
            }
            if (iMax == 0 || data2 == null || data2.getLocateFrom() == 0 || !data2.isForwardHasMore() || (interfaceC2263151DbK = this.LJIIJJI) == null) {
                return;
            }
            interfaceC2263151DbK.LJFF();
            return;
        }
        C2262301DZx c2262301DZx3 = this.LJIIJ;
        if (c2262301DZx3 != null) {
            if (c2262301DZx3.g) {
                C19290810Sh c19290810ShLIZIZ = C19287610Rb.LIZIZ(c2262301DZx3);
                if (c19290810ShLIZIZ != null) {
                    C10TZ c10tz = c19290810ShLIZIZ.a;
                    c10tz.getClass();
                    PandaProfileUserPager pandaProfileUserPager = (PandaProfileUserPager) c10tz.LIZLLL(PandaProfileUserPager.class);
                    if (pandaProfileUserPager != null) {
                        pandaProfileUserPager.oc1();
                    }
                }
            } else {
                C19291410Sn c19291410SnLIZLLL = C19288310Ri.LIZLLL(c2262301DZx3);
                if (c19291410SnLIZLLL != null) {
                    C10TZ c10tz2 = c19291410SnLIZLLL.a;
                    c10tz2.getClass();
                    PandaProfileUserPager pandaProfileUserPager2 = (PandaProfileUserPager) c10tz2.LIZLLL(PandaProfileUserPager.class);
                    if (pandaProfileUserPager2 != null) {
                        pandaProfileUserPager2.oc1();
                    }
                }
            }
        }
        if (i >= 0) {
            C2262301DZx c2262301DZx4 = this.LJIIJ;
            if (c2262301DZx4 != null && (c10uv7 = c2262301DZx4.f11873t.LIZ) != null) {
                iPl = c10uv7.Pl(0, i);
            } else {
                iPl = 0;
            }
            int i4 = i - iPl;
            if (iPl != 0) {
                if (i4 == 0 || ((recyclerView2 = this.LJI) != null && !recyclerView2.canScrollVertically(1))) {
                    C2262301DZx c2262301DZx5 = this.LJIIJ;
                    if (c2262301DZx5 != null && (c10uv5 = c2262301DZx5.f11873t.LIZ) != null) {
                        c10uv5.smoothScrollBy(0, iPl);
                    }
                } else {
                    C2262301DZx c2262301DZx6 = this.LJIIJ;
                    if (c2262301DZx6 != null && (c10uv6 = c2262301DZx6.f11873t.LIZ) != null) {
                        c10uv6.scrollBy(0, iPl);
                    }
                }
            }
            C2262301DZx c2262301DZx7 = this.LJIIJ;
            if (c2262301DZx7 != null && (postAwemeModel2 = c2262301DZx7.v.a) != null) {
                feedItemList = postAwemeModel2.k;
            } else {
                feedItemList = null;
            }
            if (i4 != 0 && feedItemList != null && feedItemList.getLocateFrom() != 0 && feedItemList.isForwardHasMore() && (c2262301DZx2 = this.LJIIJ) != null && (c10uv4 = c2262301DZx2.f11873t.LIZ) != null) {
                c10uv4.setPinOnSticked(true);
            }
            InterfaceC2262901Dav interfaceC2262901Dav2 = this.LJIIIIZZ;
            if (interfaceC2262901Dav2 != null) {
                boolValueOf2 = Boolean.valueOf(interfaceC2262901Dav2.LIZLLL());
            }
            if (C098S.LIZIZ(boolValueOf2)) {
                RecyclerView recyclerView9 = this.LJI;
                if (recyclerView9 != null) {
                    recyclerView9.smoothScrollToPosition(LJI());
                }
            } else {
                RecyclerView recyclerView10 = this.LJI;
                if (recyclerView10 != null) {
                    recyclerView10.smoothScrollBy(0, i4);
                }
            }
            RecyclerView recyclerView11 = this.LJI;
            if (recyclerView11 != null && !recyclerView11.canScrollVertically(1) && i4 == i) {
                LJJIIJZLJL(this.LJI);
                return;
            }
            return;
        }
        RecyclerView recyclerView12 = this.LJI;
        if (recyclerView12 != null) {
            iComputeVerticalScrollOffset = recyclerView12.computeVerticalScrollOffset();
        } else {
            iComputeVerticalScrollOffset = 0;
        }
        int iMax2 = Math.max(-iComputeVerticalScrollOffset, i);
        int i5 = i + iComputeVerticalScrollOffset;
        if (iMax2 != 0 && (recyclerView = this.LJI) != null) {
            recyclerView.smoothScrollBy(0, iMax2);
        }
        if (i5 != 0) {
            if (iMax2 == 0) {
                C2262301DZx c2262301DZx8 = this.LJIIJ;
                if (c2262301DZx8 != null && (c10uv3 = c2262301DZx8.f11873t.LIZ) != null) {
                    c10uv3.smoothScrollBy(0, i5);
                }
            } else {
                C2262301DZx c2262301DZx9 = this.LJIIJ;
                if (c2262301DZx9 != null && (c10uv2 = c2262301DZx9.f11873t.LIZ) != null) {
                    c10uv2.scrollBy(0, i5);
                }
            }
        }
        C2262301DZx c2262301DZx10 = this.LJIIJ;
        if (c2262301DZx10 != null && (postAwemeModel = c2262301DZx10.v.a) != null) {
            feedItemList2 = postAwemeModel.k;
        }
        if (iMax2 == 0 || feedItemList2 == null || feedItemList2.getLocateFrom() == 0 || !feedItemList2.isForwardHasMore() || (c2262301DZx = this.LJIIJ) == null || (c10uv = c2262301DZx.f11873t.LIZ) == null) {
            return;
        }
        c10uv.setPinOnSticked(true);
    }

    public final void LJJIIJZLJL(RecyclerView recyclerView) throws JSONException {
        int iLLLZL;
        boolean z;
        AbstractC1040360d4R abstractC1040360d4R;
        Context context;
        View view;
        Context context2;
        String str;
        String str2;
        int spanCount;
        boolean z2;
        PostLayoutType postLayoutType;
        boolean z3;
        float f;
        PostAwemeModel postAwemeModel;
        if (this.LJJIFFI && LJI() >= 0) {
            int iLLLZL2 = 0;
            this.LJJIFFI = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call showJustPlayAnimation position:");
            int iLJI = LJI();
            PostAwemeAdapter postAwemeAdapter = this.LJII;
            if (postAwemeAdapter != null) {
                iLLLZL = postAwemeAdapter.LLLZL();
            } else {
                iLLLZL = 0;
            }
            sb.append(iLJI + iLLLZL);
            sb.append(" indexInList:");
            sb.append(LJI());
            StringBuilderCache.release(sb);
            RecyclerView.ViewHolder viewHolderLIZJ = LIZJ();
            AbsPostAwemeModel absPostAwemeModelLJIILIIL = LJIILIIL();
            if ((absPostAwemeModelLJIILIIL instanceof PostAwemeModel) && (postAwemeModel = (PostAwemeModel) absPostAwemeModelLJIILIIL) != null) {
                z = postAwemeModel.w;
            } else {
                z = false;
            }
            if (viewHolderLIZJ instanceof ProfileAwemeHolder) {
                abstractC1040360d4R = (AbstractC1040360d4R) viewHolderLIZJ;
            } else {
                abstractC1040360d4R = null;
            }
            if (abstractC1040360d4R != null) {
                String strLJIILJJIL = LJIILJJIL();
                long jCurrentTimeMillis = this.LJJII;
                if (this.LJJIII) {
                    str = "local";
                } else {
                    str = "net";
                }
                long jCurrentTimeMillis2 = this.LJJIIJZLJL;
                if (jCurrentTimeMillis != -1) {
                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis;
                }
                if (jCurrentTimeMillis2 != -1) {
                    jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis2;
                }
                JSONObject jSONObject = new JSONObject();
                if (strLJIILJJIL == null) {
                    strLJIILJJIL = "";
                }
                jSONObject.put("previous_page", strLJIILJJIL);
                jSONObject.put("total_duration", jCurrentTimeMillis);
                jSONObject.put("scroll_duration", jCurrentTimeMillis2);
                jSONObject.put("req_status", str);
                if (z) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                jSONObject.put("use_preload_data", str2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("post_locate_render", jSONObject, "com.ss.android.ugc.aweme.profile.tab.util.PostLocateMobHelper", "com.ss.android.ugc.aweme.profile.tab.util.PostLocateMobHelper", "mobLocateRender", "(Ljava/lang/String;JLjava/lang/String;JZ)V", "0");
                final C1DYL c1dyl = (C1DYL) abstractC1040360d4R.h2(C1DYL.class);
                if (c1dyl != null) {
                    int iLJI2 = LJI();
                    InterfaceC2262901Dav interfaceC2262901Dav = this.LJIIIIZZ;
                    if (interfaceC2262901Dav != null) {
                        spanCount = interfaceC2262901Dav.getSpanCount();
                    } else {
                        spanCount = 3;
                    }
                    if (recyclerView != null && recyclerView.computeVerticalScrollOffset() != 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (UIUtils.isViewVisible(c1dyl.LJIIL())) {
                        ViewCompat.setElevation(c1dyl.LJIIL(), 1.0f);
                        C1DXT c1dxtLIZ = C1DXD.LIZ(c1dyl);
                        if (c1dxtLIZ != null) {
                            postLayoutType = c1dxtLIZ.LJIIJ;
                        } else {
                            postLayoutType = null;
                        }
                        if (postLayoutType == PostLayoutType.single) {
                            final View view2 = c1dyl.LJIIJ;
                            if (view2 != null) {
                                final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f);
                                SettingsManager settingsManager = SettingsManager.getInstance();
                                C1CY3 c1cy3 = C1CY4.LIZ;
                                C1CY3 c1cy32 = (C1CY3) settingsManager.getValueSafely("single_just_watch_anim", C1CY3.class, c1cy3);
                                if (c1cy32 != null) {
                                    c1cy3 = c1cy32;
                                }
                                objectAnimatorOfFloat.setDuration(c1cy3.LIZIZ());
                                objectAnimatorOfFloat.setInterpolator(new EaseCubicInterpolator());
                                objectAnimatorOfFloat.setStartDelay(c1cy3.LIZ());
                                Intrinsics.checkNotNull(objectAnimatorOfFloat);
                                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.07v2
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                        view2.setVisibility(8);
                                    }
                                });
                                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f);
                                objectAnimatorOfFloat2.setDuration(c1cy3.LIZLLL());
                                objectAnimatorOfFloat2.setInterpolator(new EaseCubicInterpolator());
                                Intrinsics.checkNotNull(objectAnimatorOfFloat2);
                                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.08G3
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                        objectAnimatorOfFloat.start();
                                    }
                                });
                                objectAnimatorOfFloat2.setStartDelay(c1cy3.LJ());
                                view2.setVisibility(0);
                                view2.setAlpha(0.0f);
                                objectAnimatorOfFloat2.start();
                            }
                        } else {
                            if (z2 && iLJI2 < spanCount) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (!c1dyl.LJIILIIL.isEmpty()) {
                                c1dyl.LJIILIIL.clear();
                            }
                            ViewParent parent = c1dyl.LJIIL().getParent();
                            while (parent instanceof ViewGroup) {
                                Pair<ViewGroup, boolean[]> pair = new Pair<>(parent, new boolean[2]);
                                ViewGroup viewGroup = (ViewGroup) parent;
                                ((boolean[]) pair.second)[0] = viewGroup.getClipChildren();
                                ((boolean[]) pair.second)[1] = viewGroup.getClipToPadding();
                                c1dyl.LJIILIIL.push(pair);
                                viewGroup.setClipChildren(false);
                                viewGroup.setClipToPadding(false);
                                if (z3) {
                                    if (parent instanceof C10UV) {
                                        break;
                                    } else {
                                        parent = viewGroup.getParent();
                                    }
                                } else if (parent instanceof ViewPager) {
                                    break;
                                } else {
                                    parent = viewGroup.getParent();
                                }
                            }
                            if (spanCount == 3) {
                                int i = iLJI2 % spanCount;
                                if (i != 0) {
                                    if (i != 1) {
                                        if (i == 2) {
                                            c1dyl.LJIIL().setPivotX(c1dyl.LJIIL().getWidth());
                                            c1dyl.LJIIL().setPivotY(c1dyl.LJIIL().getHeight() / 2.0f);
                                        }
                                    } else {
                                        c1dyl.LJIIL().setPivotX(c1dyl.LJIIL().getWidth() / 2.0f);
                                        c1dyl.LJIIL().setPivotY(c1dyl.LJIIL().getHeight() / 2.0f);
                                    }
                                } else {
                                    c1dyl.LJIIL().setPivotX(0.0f);
                                    c1dyl.LJIIL().setPivotY(c1dyl.LJIIL().getHeight() / 2.0f);
                                }
                            }
                            C1DXT c1dxtLIZ2 = C1DXD.LIZ(c1dyl);
                            if (c1dxtLIZ2 != null && c1dxtLIZ2.LJJIFFI() && spanCount == 2) {
                                int[] iArr = new int[2];
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c1dyl.LJIIL(), iArr);
                                if (iArr[0] < PostTabHolderHelper.LJIIJJI()) {
                                    c1dyl.LJIIL().setPivotX(0.0f);
                                } else {
                                    c1dyl.LJIIL().setPivotX(c1dyl.LJIIL().getWidth());
                                }
                                c1dyl.LJIIL().setPivotY(c1dyl.LJIIL().getHeight() / 2.0f);
                            }
                            float fDip2Px = UIUtils.dip2Px(c1dyl.LJIIL().getContext(), 12.0f);
                            TypeEvaluator<C1DYW> typeEvaluator = new TypeEvaluator<C1DYW>() { // from class: X.1DYY
                                @Override // android.animation.TypeEvaluator
                                public final C1DYW evaluate(float f2, C1DYW c1dyw, C1DYW c1dyw2) {
                                    C1DYW startValue = c1dyw;
                                    C1DYW endValue = c1dyw2;
                                    Intrinsics.checkNotNullParameter(startValue, "startValue");
                                    Intrinsics.checkNotNullParameter(endValue, "endValue");
                                    C1DYW c1dyw3 = new C1DYW(0.0f, 0.0f);
                                    float f3 = startValue.LIZ;
                                    c1dyw3.LIZ = f3 + ((endValue.LIZ - f3) * f2);
                                    float f4 = startValue.LIZIZ;
                                    c1dyw3.LIZIZ = f4 + (f2 * (endValue.LIZIZ - f4));
                                    return c1dyw3;
                                }
                            };
                            C1DXT c1dxtLIZ3 = C1DXD.LIZ(c1dyl);
                            if (c1dxtLIZ3 != null && c1dxtLIZ3.LJJIFFI()) {
                                fDip2Px = PostTabHolderHelper.LJI();
                                typeEvaluator = new TypeEvaluator<C1DYW>() { // from class: X.1DYX
                                    @Override // android.animation.TypeEvaluator
                                    public final C1DYW evaluate(float f2, C1DYW c1dyw, C1DYW c1dyw2) {
                                        C1DYW startValue = c1dyw;
                                        C1DYW endValue = c1dyw2;
                                        Intrinsics.checkNotNullParameter(startValue, "startValue");
                                        Intrinsics.checkNotNullParameter(endValue, "endValue");
                                        C1DYW c1dyw3 = new C1DYW(0.0f, 0.0f);
                                        float f3 = startValue.LIZ;
                                        c1dyw3.LIZ = f3 + (f2 * (endValue.LIZ - f3));
                                        c1dyw3.LIZIZ = PostTabHolderHelper.LJI();
                                        return c1dyw3;
                                    }
                                };
                                f = 1.05f;
                            } else {
                                f = 1.2f;
                            }
                            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(typeEvaluator, new C1DYW(1.0f, 0.0f), new C1DYW(f, fDip2Px), new C1DYW(1.0f, 0.0f));
                            valueAnimatorOfObject.setDuration(c1dyl.LJIIIIZZ * 2);
                            valueAnimatorOfObject.setInterpolator(new EaseCubicInterpolator() { // from class: X.0ffN
                                {
                                    PointF pointF = this.mControlPoint1;
                                    pointF.x = 0.25f;
                                    pointF.y = 0.0f;
                                    PointF pointF2 = this.mControlPoint2;
                                    pointF2.x = 0.75f;
                                    pointF2.y = 1.0f;
                                }
                            });
                            valueAnimatorOfObject.addUpdateListener(new AUListenerS230S0100000_48(c1dyl, 5));
                            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfObject, new Animator.AnimatorListener() { // from class: X.1DYM
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    float fLJI;
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    c1dyl.LJIIL().setScaleX(1.0f);
                                    c1dyl.LJIIL().setScaleY(1.0f);
                                    if (c1dyl.LJIIL() instanceof FixRatioRoundFrameLayout) {
                                        C1DXT c1dxtLIZ4 = C1DXD.LIZ(c1dyl);
                                        if (c1dxtLIZ4 != null && c1dxtLIZ4.LJJIFFI()) {
                                            fLJI = PostTabHolderHelper.LJI();
                                        } else {
                                            fLJI = 0.0f;
                                        }
                                        View viewLJIIL = c1dyl.LJIIL();
                                        Intrinsics.checkNotNull(viewLJIIL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.tab.adapter.awemelist.widget.FixRatioRoundFrameLayout");
                                        ((FixRatioRoundFrameLayout) viewLJIIL).setRadius(fLJI);
                                    }
                                    ViewCompat.setElevation(c1dyl.LJIIL(), 0.0f);
                                    C1DYL c1dyl2 = c1dyl;
                                    while (!c1dyl2.LJIILIIL.isEmpty()) {
                                        Pair<ViewGroup, boolean[]> pairPop = c1dyl2.LJIILIIL.pop();
                                        ((ViewGroup) pairPop.first).setClipChildren(((boolean[]) pairPop.second)[0]);
                                        ((ViewGroup) pairPop.first).setClipToPadding(((boolean[]) pairPop.second)[1]);
                                    }
                                }
                            });
                            valueAnimatorOfObject.start();
                        }
                    }
                }
            }
            if (((Boolean) ProfileLocateAwemeAccessibilityFix.LIZ.getValue()).booleanValue()) {
                Fragment fragmentLJFF = LJFF();
                if (fragmentLJFF != null && (context2 = fragmentLJFF.getContext()) != null) {
                    try {
                        boolean zIsEnabled = ((AccessibilityManager) context2.getSystemService("accessibility")).isEnabled();
                        boolean zLIZLLL = C0HHR.LIZLLL(context2, true);
                        if (!zIsEnabled || !zLIZLLL) {
                            return;
                        }
                    } catch (Throwable unused) {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                Fragment fragmentLJFF2 = LJFF();
                if (fragmentLJFF2 != null) {
                    context = fragmentLJFF2.getContext();
                } else {
                    context = null;
                }
                if (!C0HHR.LIZIZ(context)) {
                    return;
                }
            }
            if (LJI() >= 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("call requestFocusWhenAccessibility position:");
                int iLJI3 = LJI();
                PostAwemeAdapter postAwemeAdapter2 = this.LJII;
                if (postAwemeAdapter2 != null) {
                    iLLLZL2 = postAwemeAdapter2.LLLZL();
                }
                sb2.append(iLJI3 + iLLLZL2);
                sb2.append(" indexInList:");
                sb2.append(LJI());
                StringBuilderCache.release(sb2);
                final RecyclerView.ViewHolder viewHolderLIZJ2 = LIZJ();
                if (viewHolderLIZJ2 != null && (view = viewHolderLIZJ2.itemView) != null) {
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0BGD
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolderLIZJ2.itemView, R.id.p23);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.sendAccessibilityEvent(128);
                            }
                        }
                    });
                }
            }
        }
    }

    public final <T> T LJJIIZI(T t2, T t3) {
        if (LJIJ(this)) {
            return t3;
        }
        return t2;
    }
}
