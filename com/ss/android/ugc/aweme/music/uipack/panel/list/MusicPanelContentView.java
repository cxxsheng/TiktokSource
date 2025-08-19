package com.ss.android.ugc.aweme.music.uipack.panel.list;

import X.C0O61;
import X.C0XNL;
import X.C1234190i74;
import X.C1369710lde;
import X.C1373670lk2;
import X.C1374850llw;
import X.C1473905j4;
import X.C1DQD;
import X.C1DQF;
import X.C1DQS;
import X.C1DSB;
import X.C1DTC;
import X.C1DTD;
import X.C1DTH;
import X.C1DTO;
import X.C1DU1;
import X.C1DU3;
import X.C1DUZ;
import X.InterfaceC2199501Avx;
import X.InterfaceC2260471DSw;
import X.InterfaceC2260511DTa;
import X.InterfaceC2260521DTb;
import X.InterfaceC2260781DUb;
import X.InterfaceC538910Ky6;
import X.InterfaceC538920Ky7;
import X.InterfaceC538980KyD;
import X.InterfaceC744600T2p;
import Y.ACListenerS66S0100000_29;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.StyleRecommendTextManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.lazy.LazyViewPager;
import com.ss.android.ugc.aweme.music.aimusic.ICollectMusicManager;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;
import com.ss.android.ugc.aweme.music.dependencies.IMusicInternalService;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.RecommendForChooseMusic;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.service.MusicAbilityServiceImpl;
import com.ss.android.ugc.aweme.music.uipack.panel.list.MusicPanelContentView;
import com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.CollectMusicListView;
import com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.HotMusicListView;
import com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.ImportMediaListView;
import com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.RecentMusicListView;
import com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.RecommendMusicListView;
import com.ss.android.ugc.aweme.music.uipack.view.MusicUIPackImageTextView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class MusicPanelContentView implements C1DQD, C1DTC {
    public final Activity LIZ;
    public final InterfaceC2260511DTa LIZIZ;
    public final Function3<Integer, Boolean, Boolean, Unit> LIZJ;
    public boolean LIZLLL;
    public View LJ;
    public StyleTabLayout LJFF;
    public View LJI;
    public ViewGroup LJII;
    public ViewGroup LJIIIIZZ;
    public View LJIIIZ;
    public LazyViewPager LJIIJ;
    public final List<InterfaceC2260521DTb<?>> LJIIJJI;
    public final List<Integer> LJIIL;
    public LinearLayout LJIILIIL;
    public LinearLayout LJIILJJIL;
    public TextView LJIILL;
    public ImageView LJIILLIIL;
    public RecommendMusicListView LJIIZILJ;
    public HotMusicListView LJIJ;
    public RecentMusicListView LJIJI;
    public CollectMusicListView LJIJJ;
    public int LJIJJLI;
    public InterfaceC2199501Avx LJIL;
    public InterfaceC2260471DSw LJJ;
    public InterfaceC2260781DUb LJJI;
    public C1DU3 LJJIFFI;
    public C1DUZ LJJII;
    public boolean LJJIII;
    public Map<String, String> LJJIIJ;
    public MusicBuzModel LJJIIJZLJL;
    public int LJJIIZ;
    public RecommendForChooseMusic LJJIIZI;
    public final List<MusicBuzModel> LJJIJ;
    public int LJJIJIIJI;
    public int LJJIJIIJIL;
    public final boolean LJJIJIL;
    public boolean LJJIJL;
    public boolean LJJIJLIJ;
    public MusicEditMobParams LJJIL;
    public final boolean LJJIZ;
    public final boolean LJJJ;
    public final C1DU1 LJJJI;
    public String LJJJIL;
    public String LJJJJ;
    public long LJJJJI;

    @Override // X.C1DTC
    public final int LIZLLL() {
        return this.LJJIJIIJIL;
    }

    @Override // X.C1DTC
    public final int LJ() {
        return this.LJJIJIIJI;
    }

    @Override // X.C1DTC
    public final MusicBuzModel LJI() {
        return this.LJJIIJZLJL;
    }

    @Override // X.C1DQD
    public final Activity getCurActivity() {
        return this.LIZ;
    }

    @Override // X.C1DQD
    public final boolean LLILLIZIL() {
        if (this.LJ != null) {
            return true;
        }
        return false;
    }

    public final void LJIILJJIL() {
        C1DTH adapter;
        RecommendMusicListView recommendMusicListView = this.LJIIZILJ;
        if (recommendMusicListView != null && (adapter = recommendMusicListView.getAdapter()) != null) {
            adapter.LLLLLJIL();
        }
    }

    @Override // X.C1DQD
    public final MusicBuzModel getModel() {
        RecommendMusicListView recommendMusicListView = this.LJIIZILJ;
        if (recommendMusicListView != null) {
            return recommendMusicListView.getModel();
        }
        return null;
    }

    public final void LJIIJ() {
        String str;
        LJIJI(0);
        InterfaceC2260471DSw interfaceC2260471DSw = this.LJJ;
        if (interfaceC2260471DSw != null) {
            if (this.LJIJJLI == 0) {
                str = "recommend";
            } else {
                str = "recommend_favourite";
            }
            interfaceC2260471DSw.LJIJJ(null, str, false, false, false);
        }
    }

    public final void LJIIJJI() {
        RecommendMusicListView recommendMusicListView = this.LJIIZILJ;
        if (recommendMusicListView != null) {
            recommendMusicListView.LJ(false);
        }
        CollectMusicListView collectMusicListView = this.LJIJJ;
        if (collectMusicListView != null) {
            collectMusicListView.LJ(false);
        }
        RecentMusicListView recentMusicListView = this.LJIJI;
        if (recentMusicListView != null) {
            recentMusicListView.LJ(false);
        }
        HotMusicListView hotMusicListView = this.LJIJ;
        if (hotMusicListView != null) {
            hotMusicListView.LJ(false);
        }
    }

    @Override // X.C1DTC
    public final boolean LJIIIIZZ() {
        if (this.LJ == null) {
            return false;
        }
        LJIIJ();
        this.LJJIIJZLJL = null;
        RecommendMusicListView recommendMusicListView = this.LJIIZILJ;
        if (recommendMusicListView != null) {
            recommendMusicListView.LJ(false);
        }
        CollectMusicListView collectMusicListView = this.LJIJJ;
        if (collectMusicListView != null) {
            collectMusicListView.LJ(false);
        }
        RecentMusicListView recentMusicListView = this.LJIJI;
        if (recentMusicListView != null) {
            recentMusicListView.LJ(false);
        }
        HotMusicListView hotMusicListView = this.LJIJ;
        if (hotMusicListView != null) {
            hotMusicListView.LJ(false);
        }
        InterfaceC2260471DSw interfaceC2260471DSw = this.LJJ;
        if (interfaceC2260471DSw != null) {
            interfaceC2260471DSw.LJIIL(-1, null, null);
            return true;
        }
        return true;
    }

    public final void LJJ() {
        C1DTH adapter;
        int i;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        MusicUIPackImageTextView musicUIPackImageTextView;
        RecommendMusicListView recommendMusicListView = this.LJIIZILJ;
        if (recommendMusicListView != null && (i = (adapter = recommendMusicListView.getAdapter()).r) >= 0) {
            RecyclerView recyclerView = adapter.p;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
            } else {
                viewHolderFindViewHolderForAdapterPosition = null;
            }
            if ((viewHolderFindViewHolderForAdapterPosition instanceof C1DTD) && (musicUIPackImageTextView = ((C1DTD) viewHolderFindViewHolderForAdapterPosition).d) != null) {
                musicUIPackImageTextView.LJI(true);
            }
        }
    }

    public final void LJIIL() {
        String str;
        InterfaceC2260471DSw interfaceC2260471DSw = this.LJJ;
        if (interfaceC2260471DSw != null) {
            interfaceC2260471DSw.LJIILIIL(this.LJJIL);
        }
        int i = this.LJIJJLI;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        str = "";
                    } else {
                        str = "recent";
                    }
                } else {
                    str = "favorite";
                }
            } else {
                str = "hot";
            }
        } else {
            str = "recommend";
        }
        MusicEditMobParams params = this.LJJIL;
        Intrinsics.checkNotNullParameter(params, "params");
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        HashMap map = new HashMap();
        map.put("enter_from", params.LJ.invoke());
        map.put("creation_id", params.LIZ);
        map.put("content_source", params.LIZIZ);
        map.put("content_type", params.LIZLLL);
        map.put("shoot_way", params.LIZJ);
        map.put("tab_name", str);
        map.put("enter_method", "search_icon");
        c1dqsLJIIJ.onEventV3("music_panel_search_click", map);
    }

    public final void LJIILL() {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3 = null;
        if (this.LJJIJLIJ) {
            LinearLayout linearLayout = this.LJIILJJIL;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            RecommendMusicListView recommendMusicListView = this.LJIIZILJ;
            if (recommendMusicListView != null) {
                layoutParams3 = recommendMusicListView.getLayoutParams();
            }
            if ((layoutParams3 instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams3) != null) {
                layoutParams2.addRule(3, R.id._8y_res_0x7f0a05c9);
            }
            ImageView imageView = this.LJIILLIIL;
            if (imageView != null) {
                C1373670lk2.LIZLLL(imageView, new ALambdaS879S0100000_48(this, 349));
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.LJIILJJIL;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        RecommendMusicListView recommendMusicListView2 = this.LJIIZILJ;
        if (recommendMusicListView2 != null) {
            layoutParams3 = recommendMusicListView2.getLayoutParams();
        }
        if (!(layoutParams3 instanceof RelativeLayout.LayoutParams) || (layoutParams = (RelativeLayout.LayoutParams) layoutParams3) == null) {
            return;
        }
        layoutParams.addRule(3, R.id.v4__res_0x7f0a90bb);
    }

    @Override // X.C1DTC
    public final void LIZ(int i) {
        this.LJJIIZ = i;
    }

    @Override // X.C1DTC
    public final void LIZJ(MusicBuzModel musicBuzModel) {
        this.LJJIIJZLJL = musicBuzModel;
    }

    @Override // X.C1DTC
    public final void LJFF(int i) {
        LJIJI(i);
    }

    public final void LJIJ(MusicEditMobParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJJIL = params;
    }

    public final void LJIILIIL(boolean z) {
        Iterator<InterfaceC2260521DTb<?>> it = this.LJIIJJI.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(z);
        }
    }

    public final void LJIJI(int i) {
        this.LJJIJIIJIL = i;
        Iterator<InterfaceC2260521DTb<?>> it = this.LJIIJJI.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(i);
        }
    }

    public final void LJIJJLI(List<MusicBuzModel> list) {
        ((ArrayList) this.LJJIJ).clear();
        if (list != null) {
            ((ArrayList) this.LJJIJ).addAll(list);
        }
    }

    public final void LJIL(int i) {
        this.LJJIJIIJI = i;
        Iterator it = ((ArrayList) this.LJIIJJI).iterator();
        while (it.hasNext()) {
            ((InterfaceC2260521DTb) it.next()).LIZ(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x000d  */
    @Override // X.C1DTC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(int r3) {
        /*
            r2 = this;
            r1 = 1
            if (r3 == 0) goto Ld
            com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.RecommendMusicListView r0 = r2.LJIIZILJ
            if (r0 == 0) goto La
            r0.LJ(r1)
        La:
            r0 = 3
            if (r3 == r0) goto L17
        Ld:
            com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.RecentMusicListView r0 = r2.LJIJI
            if (r0 == 0) goto L14
            r0.LJ(r1)
        L14:
            r0 = 2
            if (r3 == r0) goto L20
        L17:
            com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.CollectMusicListView r0 = r2.LJIJJ
            if (r0 == 0) goto L1e
            r0.LJ(r1)
        L1e:
            if (r3 == r1) goto L27
        L20:
            com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.HotMusicListView r0 = r2.LJIJ
            if (r0 == 0) goto L27
            r0.LJ(r1)
        L27:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.uipack.panel.list.MusicPanelContentView.LJII(int):void");
    }

    public final C1DTO LJIIIZ(int i) {
        return new C1DTO(this.LJJIFFI, this.LJJ, this, this.LJJI, this.LJJIJL, this.LJJJJ, this.LJJJJI, this.LJJIL, this.LJJIIJ, this.LJJIIZI, this.LJJIJ, this.LJJIII, this.LIZLLL, i, this.LJJJIL, this.LIZIZ.LJIIIZ());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJ(com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r6) {
        /*
            r5 = this;
            r4 = 0
            if (r6 == 0) goto L75
            com.ss.android.ugc.aweme.music.model.Music r0 = r6.getMusic()
        L7:
            r3 = 1
            r2 = 0
            if (r0 != 0) goto L50
            com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r0 = r5.LJJIIJZLJL
            if (r0 == 0) goto L15
            com.ss.android.ugc.aweme.music.model.Music r0 = r0.getMusic()
            if (r0 != 0) goto L50
        L15:
            r1 = 0
        L16:
            r5.LJJIIJZLJL = r6
            r5.LIZLLL = r3
            com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.RecommendMusicListView r0 = r5.LJIIZILJ
            if (r0 == 0) goto L21
            r0.setShouldSelectedMusicInsetIntoRec(r3)
        L21:
            if (r1 == 0) goto L4f
            android.view.View r0 = r5.LJ
            if (r0 == 0) goto L4f
            com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.RecommendMusicListView r0 = r5.LJIIZILJ
            if (r0 == 0) goto L2e
            r0.LJIILLIIL()
        L2e:
            com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.RecentMusicListView r0 = r5.LJIJI
            if (r0 == 0) goto L35
            r0.LJIILJJIL()
        L35:
            X.1DTa r0 = r5.LIZIZ
            boolean r0 = r0.LJIIJJI()
            if (r0 != 0) goto L42
            int r1 = r5.LJIJJLI
            r0 = 4
            if (r1 == r0) goto L4f
        L42:
            r5.LJJIIZ = r2
            com.ss.android.ugc.tools.view.style.StyleTabLayout r1 = r5.LJFF
            if (r1 == 0) goto L4f
            X.0llw r0 = r1.getTabAt(r2)
            r1.selectTab(r0)
        L4f:
            return
        L50:
            if (r6 == 0) goto L73
            com.ss.android.ugc.aweme.music.model.Music r0 = r6.getMusic()
            if (r0 == 0) goto L73
            java.lang.String r1 = r0.getMid()
            if (r1 == 0) goto L73
            com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r0 = r5.LJJIIJZLJL
            if (r0 == 0) goto L6c
            com.ss.android.ugc.aweme.music.model.Music r0 = r0.getMusic()
            if (r0 == 0) goto L6c
            java.lang.String r4 = r0.getMid()
        L6c:
            boolean r0 = r1.equals(r4)
            if (r0 != r3) goto L73
            goto L15
        L73:
            r1 = 1
            goto L16
        L75:
            r0 = r4
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.uipack.panel.list.MusicPanelContentView.LJIJJ(com.ss.android.ugc.aweme.music.new_model.MusicBuzModel):void");
    }

    public final void LJIILLIIL(FrameLayout frameLayout) {
        RelativeLayout.LayoutParams layoutParams;
        C1374850llw tabAt;
        View view;
        if (this.LJ == null) {
            this.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d0300, frameLayout, true);
            C1DQF c1dqfLIZLLL = C1234190i74.LIZ.LIZLLL(this);
            Intrinsics.checkNotNull(c1dqfLIZLLL);
            this.LJIL = c1dqfLIZLLL;
            View view2 = this.LJ;
            if (view2 != null) {
                this.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.q___res_0x7f0a72ac);
                this.LJFF = (StyleTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.vm7);
                this.LJII = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._2p__res_0x7f0aba9c);
                this.LJIIIIZZ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.lnr);
                this.LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.lns);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.rsp);
                String string = view2.getContext().getResources().getString(R.string.__res_0x7f116040);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                textView.setText(string);
                this.LJIILIIL = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.dbg);
                this.LJIILJJIL = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._8y_res_0x7f0a05c9);
                this.LJIILL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._8x_res_0x7f0a05c8);
                this.LJIILLIIL = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._8w_res_0x7f0a05c7);
                LazyViewPager lazyViewPager = (LazyViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.lwo);
                this.LJIIJ = lazyViewPager;
                ViewGroup.LayoutParams layoutParams2 = null;
                if (lazyViewPager != null) {
                    C0O61 c0o61 = new C0O61();
                    ((ArrayList) this.LJIIJJI).clear();
                    Activity activity = this.LIZ;
                    InterfaceC2260511DTa interfaceC2260511DTa = this.LIZIZ;
                    InterfaceC2199501Avx interfaceC2199501Avx = this.LJIL;
                    if (interfaceC2199501Avx == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("musicDownloadPlayHelper");
                        interfaceC2199501Avx = null;
                    }
                    RecommendMusicListView recommendMusicListView = new RecommendMusicListView(activity, interfaceC2260511DTa, interfaceC2199501Avx, this.LIZIZ.LJIIIIZZ(), LJIIIZ(0));
                    ((ArrayList) this.LJIIJJI).add(recommendMusicListView);
                    this.LJIIZILJ = recommendMusicListView;
                    if (this.LJJJ) {
                        Activity activity2 = this.LIZ;
                        InterfaceC2260511DTa interfaceC2260511DTa2 = this.LIZIZ;
                        InterfaceC2199501Avx interfaceC2199501Avx2 = this.LJIL;
                        if (interfaceC2199501Avx2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("musicDownloadPlayHelper");
                            interfaceC2199501Avx2 = null;
                        }
                        HotMusicListView hotMusicListView = new HotMusicListView(activity2, interfaceC2260511DTa2, interfaceC2199501Avx2, LJIIIZ(1));
                        ((ArrayList) this.LJIIJJI).add(hotMusicListView);
                        this.LJIJ = hotMusicListView;
                    }
                    if (this.LIZIZ.LIZJ()) {
                        Activity activity3 = this.LIZ;
                        InterfaceC2260511DTa interfaceC2260511DTa3 = this.LIZIZ;
                        InterfaceC2199501Avx interfaceC2199501Avx3 = this.LJIL;
                        if (interfaceC2199501Avx3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("musicDownloadPlayHelper");
                            interfaceC2199501Avx3 = null;
                        }
                        CollectMusicListView collectMusicListView = new CollectMusicListView(activity3, interfaceC2199501Avx3, interfaceC2260511DTa3, LJIIIZ(2));
                        ((ArrayList) this.LJIIJJI).add(collectMusicListView);
                        this.LJIJJ = collectMusicListView;
                    }
                    if (this.LJJIZ) {
                        Activity activity4 = this.LIZ;
                        InterfaceC2260511DTa interfaceC2260511DTa4 = this.LIZIZ;
                        InterfaceC2199501Avx interfaceC2199501Avx4 = this.LJIL;
                        if (interfaceC2199501Avx4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("musicDownloadPlayHelper");
                            interfaceC2199501Avx4 = null;
                        }
                        RecentMusicListView recentMusicListView = new RecentMusicListView(activity4, interfaceC2199501Avx4, interfaceC2260511DTa4, LJIIIZ(3));
                        ((ArrayList) this.LJIIJJI).add(recentMusicListView);
                        this.LJIJI = recentMusicListView;
                    }
                    List<InterfaceC2260521DTb<?>> list = this.LJIIJJI;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        InterfaceC2260521DTb interfaceC2260521DTb = (InterfaceC2260521DTb) it.next();
                        Intrinsics.checkNotNull(interfaceC2260521DTb, "null cannot be cast to non-null type android.view.View");
                        arrayList.add(interfaceC2260521DTb);
                    }
                    if (!arrayList.isEmpty()) {
                        ((ArrayList) c0o61.a).clear();
                        ((ArrayList) c0o61.a).addAll(arrayList);
                        c0o61.notifyDataSetChanged();
                    }
                    lazyViewPager.setAdapter(c0o61);
                }
                LazyViewPager lazyViewPager2 = this.LJIIJ;
                if (lazyViewPager2 != null) {
                    lazyViewPager2.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.1DTP
                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageScrollStateChanged(int i) {
                        }

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageScrolled(int i, float f, int i2) {
                        }

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageSelected(int i) {
                            CollectMusicListView collectMusicListView2;
                            MusicBuzModel.CollectionType collectionType;
                            C1DTI adapter;
                            MusicBuzModel musicBuzModelLLLLLJLJLL;
                            CollectMusicListView collectMusicListView3;
                            if (!IMusicExternalServiceKt.LIZ().LJI().isLogin() && i == ((ArrayList) this.a.LJIIL).indexOf(2)) {
                                return;
                            }
                            MusicPanelContentView musicPanelContentView = this.a;
                            if (i == ((ArrayList) musicPanelContentView.LJIIL).indexOf(2)) {
                                musicPanelContentView.LJIJJLI = 2;
                                if (musicPanelContentView.LJJIJIL && (collectMusicListView3 = musicPanelContentView.LJIJJ) != null) {
                                    collectMusicListView3.D.LJI();
                                }
                            } else if (i == ((ArrayList) musicPanelContentView.LJIIL).indexOf(0)) {
                                if (musicPanelContentView.LJIJJLI == 2 && (collectMusicListView2 = musicPanelContentView.LJIJJ) != null) {
                                    C1DTI adapter2 = collectMusicListView2.getAdapter();
                                    if (adapter2 != null && (musicBuzModelLLLLLJLJLL = adapter2.LLLLLJLJLL()) != null) {
                                        collectionType = musicBuzModelLLLLLJLJLL.getCollectionType();
                                    } else {
                                        collectionType = null;
                                    }
                                    if (collectionType == MusicBuzModel.CollectionType.NOT_COLLECTED && (adapter = collectMusicListView2.getAdapter()) != null) {
                                        adapter.LLLLLILLIL();
                                    }
                                }
                                RecommendMusicListView recommendMusicListView2 = musicPanelContentView.LJIIZILJ;
                                if (recommendMusicListView2 != null) {
                                    recommendMusicListView2.LJIILLIIL();
                                }
                                musicPanelContentView.LJIJJLI = 0;
                            } else if (i == ((ArrayList) musicPanelContentView.LJIIL).indexOf(3)) {
                                musicPanelContentView.LJIJJLI = 3;
                                RecentMusicListView recentMusicListView2 = musicPanelContentView.LJIJI;
                                if (recentMusicListView2 != null) {
                                    recentMusicListView2.LJIILJJIL();
                                }
                            } else if (i == ((ArrayList) musicPanelContentView.LJIIL).indexOf(1)) {
                                musicPanelContentView.LJIJJLI = 1;
                                HotMusicListView hotMusicListView2 = musicPanelContentView.LJIJ;
                                if (hotMusicListView2 != null) {
                                    hotMusicListView2.LJIILJJIL();
                                }
                            } else if (i == ((ArrayList) musicPanelContentView.LJIIL).indexOf(4)) {
                                musicPanelContentView.LJIJJLI = 4;
                            }
                            if (musicPanelContentView.LJJIIJZLJL == null) {
                                musicPanelContentView.LJJIIZ = musicPanelContentView.LJIJJLI;
                            }
                        }
                    });
                }
                StyleTabLayout styleTabLayout = this.LJFF;
                if (styleTabLayout != null) {
                    styleTabLayout.setDefaultAddTab(false);
                    styleTabLayout.setSelectedTabIndicatorColor(ResourcesCompat.getColor(styleTabLayout.getContext().getResources(), R.color.__res_0x7f0603ae, null));
                    styleTabLayout.setTabTextColors(ResourcesCompat.getColor(styleTabLayout.getContext().getResources(), R.color.__res_0x7f0603af, null), ResourcesCompat.getColor(styleTabLayout.getContext().getResources(), R.color.__res_0x7f0603ae, null));
                    styleTabLayout.setupWithViewPager(this.LJIIJ);
                }
                if (!this.LIZIZ.LIZ()) {
                    ViewGroup viewGroup = this.LJIIIIZZ;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(0);
                    }
                } else {
                    ViewGroup viewGroup2 = this.LJIIIIZZ;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(8);
                    }
                }
                ViewGroup viewGroup3 = this.LJII;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(8);
                }
                View view3 = this.LJI;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                IMusicExternalService iMusicExternalService = (IMusicExternalService) ServiceManagerExt.getOrNull(IMusicExternalService.class);
                if (iMusicExternalService != null && iMusicExternalService.LJIIIIZZ().enableFontScaleModeInCamera() && (view = this.LJIIIZ) != null) {
                    iMusicExternalService.LJIIIIZZ().zoomView(view, true);
                }
                if (!this.LIZIZ.LJIIJ()) {
                    ViewGroup viewGroup4 = this.LJII;
                    if (viewGroup4 != null) {
                        viewGroup4.setVisibility(8);
                    }
                    View view4 = this.LJI;
                    if (view4 != null) {
                        view4.setVisibility(8);
                    }
                }
                View view5 = this.LJI;
                if (view5 != null) {
                    view5.setContentDescription(string);
                    C1473905j4.LIZIZ(view5);
                }
                ViewGroup viewGroup5 = this.LJII;
                if (viewGroup5 != null) {
                    viewGroup5.setContentDescription(string);
                    C1473905j4.LIZIZ(viewGroup5);
                }
                View view6 = this.LJI;
                if (view6 != null) {
                    C1373670lk2.LIZLLL(view6, new ALambdaS879S0100000_48(this, 350));
                }
                ViewGroup viewGroup6 = this.LJII;
                if (viewGroup6 != null) {
                    C1373670lk2.LIZLLL(viewGroup6, new ALambdaS879S0100000_48(this, 351));
                }
                ViewGroup viewGroup7 = this.LJIIIIZZ;
                if (viewGroup7 != null) {
                    C1373670lk2.LIZLLL(viewGroup7, new ALambdaS860S0100000_29(this, 594));
                }
                StyleTabLayout styleTabLayout2 = this.LJFF;
                if (styleTabLayout2 != null) {
                    styleTabLayout2.setVisibility(0);
                }
                StyleTabLayout styleTabLayout3 = this.LJFF;
                if (styleTabLayout3 != null) {
                    styleTabLayout3.setSelectedTabIndicatorColor(ResourcesCompat.getColor(styleTabLayout3.getContext().getResources(), R.color.__res_0x7f0603ae, null));
                    Context context = styleTabLayout3.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C1369710lde c1369710lde = new C1369710lde(context, 0);
                    c1369710lde.setText(StyleRecommendTextManager.LIZ(3));
                    c1369710lde.setSelectColor(ResourcesCompat.getColor(c1369710lde.getContext().getResources(), R.color.__res_0x7f0603ae, null));
                    c1369710lde.setUnSelectColor(ResourcesCompat.getColor(c1369710lde.getContext().getResources(), R.color.__res_0x7f0603af, null));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1369710lde, new ACListenerS66S0100000_29(this, 39));
                    c1369710lde.setContentDescription(StyleRecommendTextManager.LIZ(3));
                    C1473905j4.LIZIZ(c1369710lde);
                    styleTabLayout3.setTabMargin(0);
                    C1374850llw c1374850llwNewTab = styleTabLayout3.newTab();
                    c1374850llwNewTab.LJ = c1369710lde;
                    c1374850llwNewTab.LIZJ();
                    styleTabLayout3.addTab(c1374850llwNewTab);
                    ((ArrayList) this.LJIIL).add(0);
                    if (this.LJJJ) {
                        Context context2 = styleTabLayout3.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        C1369710lde c1369710lde2 = new C1369710lde(context2, 0);
                        String string2 = c1369710lde2.getContext().getResources().getString(R.string.__res_0x7f116f40);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        c1369710lde2.setText(string2);
                        c1369710lde2.setSelectColor(ResourcesCompat.getColor(c1369710lde2.getContext().getResources(), R.color.__res_0x7f0603ae, null));
                        c1369710lde2.setUnSelectColor(ResourcesCompat.getColor(c1369710lde2.getContext().getResources(), R.color.__res_0x7f0603af, null));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1369710lde2, new ACListenerS66S0100000_29(this, 40));
                        c1369710lde2.setContentDescription(string2);
                        C1473905j4.LIZIZ(c1369710lde2);
                        C1374850llw c1374850llwNewTab2 = styleTabLayout3.newTab();
                        c1374850llwNewTab2.LJ = c1369710lde2;
                        c1374850llwNewTab2.LIZJ();
                        styleTabLayout3.addTab(c1374850llwNewTab2);
                        ((ArrayList) this.LJIIL).add(1);
                    }
                    if (this.LIZIZ.LIZJ()) {
                        Context context3 = styleTabLayout3.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        C1369710lde c1369710lde3 = new C1369710lde(context3, 0);
                        c1369710lde3.setText(c1369710lde3.getContext().getResources().getString(R.string.__res_0x7f116ebf));
                        c1369710lde3.setSelectColor(ResourcesCompat.getColor(c1369710lde3.getContext().getResources(), R.color.__res_0x7f0603ae, null));
                        c1369710lde3.setUnSelectColor(ResourcesCompat.getColor(c1369710lde3.getContext().getResources(), R.color.__res_0x7f0603af, null));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1369710lde3, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.music.uipack.panel.list.MusicPanelContentView$initTabs$1$3$1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view7) {
                                ViewEventTracker.onViewClick(view7);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view7);
                                } else {
                                    OperateMonitor.onClick(view7, MusicPanelContentView$initTabs$1$3$1.class.getName());
                                    LIZ(this, view7);
                                }
                            }

                            public static void LIZ(MusicPanelContentView$initTabs$1$3$1 musicPanelContentView$initTabs$1$3$1, View view7) {
                                String simpleName;
                                String str;
                                musicPanelContentView$initTabs$1$3$1.getClass();
                                if (!IMusicExternalServiceKt.LIZ().LJI().isLogin()) {
                                    Bundle bundle = new Bundle();
                                    if (musicPanelContentView$initTabs$1$3$1.a.LJJIJL) {
                                        str = "video_edit_page";
                                    } else {
                                        str = "video_shoot_page";
                                    }
                                    bundle.putString("enter_from", str);
                                    bundle.putString("enter_method", "edit_page_recommend_favourite");
                                    InterfaceC538980KyD interfaceC538980KyDLJI = IMusicExternalServiceKt.LIZ().LJI();
                                    MusicPanelContentView musicPanelContentView = musicPanelContentView$initTabs$1$3$1.a;
                                    interfaceC538980KyDLJI.LIZIZ(musicPanelContentView.LIZ, bundle, new ALambdaS932S0100000_48(musicPanelContentView, 283));
                                } else {
                                    C1DSB.LIZIZ(musicPanelContentView$initTabs$1$3$1.a.LJJIL, "favorite");
                                    musicPanelContentView$initTabs$1$3$1.a.getClass();
                                    MusicPanelContentView musicPanelContentView2 = musicPanelContentView$initTabs$1$3$1.a;
                                    StyleTabLayout styleTabLayout4 = musicPanelContentView2.LJFF;
                                    if (styleTabLayout4 != null) {
                                        styleTabLayout4.selectTab(styleTabLayout4.getTabAt(((ArrayList) musicPanelContentView2.LJIIL).indexOf(2)));
                                    }
                                }
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(musicPanelContentView$initTabs$1$3$1.toString());
                                        sb.append(',');
                                        if (view7 == null) {
                                            simpleName = null;
                                        } else {
                                            simpleName = view7.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.pa.lis.MusicPanelContentView$initTabs$1$3$1", "com_ss_android_ugc_aweme_music_uipack_panel_list_MusicPanelContentView$initTabs$1$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                        c1369710lde3.setContentDescription(c1369710lde3.getContext().getResources().getString(R.string.__res_0x7f116ebf));
                        C1473905j4.LIZIZ(c1369710lde3);
                        C1374850llw c1374850llwNewTab3 = styleTabLayout3.newTab();
                        c1374850llwNewTab3.LJ = c1369710lde3;
                        c1374850llwNewTab3.LIZJ();
                        styleTabLayout3.addTab(c1374850llwNewTab3);
                        ((ArrayList) this.LJIIL).add(2);
                    }
                    if (this.LJJIZ) {
                        Context context4 = styleTabLayout3.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        C1369710lde c1369710lde4 = new C1369710lde(context4, 0);
                        c1369710lde4.setText(c1369710lde4.getContext().getResources().getString(R.string.__res_0x7f11703b));
                        c1369710lde4.setSelectColor(ResourcesCompat.getColor(c1369710lde4.getContext().getResources(), R.color.__res_0x7f0603ae, null));
                        c1369710lde4.setUnSelectColor(ResourcesCompat.getColor(c1369710lde4.getContext().getResources(), R.color.__res_0x7f0603af, null));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1369710lde4, new ACListenerS66S0100000_29(this, 41));
                        c1369710lde4.setContentDescription(c1369710lde4.getContext().getResources().getString(R.string.__res_0x7f11703b));
                        C1473905j4.LIZIZ(c1369710lde4);
                        styleTabLayout3.setTabMargin(0);
                        C1374850llw c1374850llwNewTab4 = styleTabLayout3.newTab();
                        c1374850llwNewTab4.LJ = c1369710lde4;
                        c1374850llwNewTab4.LIZJ();
                        styleTabLayout3.addTab(c1374850llwNewTab4);
                        ((ArrayList) this.LJIIL).add(3);
                    }
                    styleTabLayout3.a = new InterfaceC744600T2p() { // from class: com.ss.android.ugc.aweme.music.uipack.panel.list.MusicPanelContentView$initTabs$1$5
                        @Override // X.InterfaceC744600T2p
                        public final void LIZIZ(C1374850llw c1374850llw) {
                        }

                        @Override // X.InterfaceC744600T2p
                        public final void LIZJ(C1374850llw c1374850llw) {
                        }

                        /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
                        @Override // X.InterfaceC744600T2p
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LIZ(X.C1374850llw r7, boolean r8) throws android.content.res.Resources.NotFoundException {
                            /*
                                r6 = this;
                                com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService r0 = com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt.LIZ()
                                X.0KyD r0 = r0.LJI()
                                boolean r0 = r0.isLogin()
                                r2 = 0
                                if (r0 != 0) goto L6e
                                if (r7 == 0) goto L74
                                int r2 = r7.LIZLLL
                                com.ss.android.ugc.aweme.music.uipack.panel.list.MusicPanelContentView r0 = r6.LIZ
                                java.util.List<java.lang.Integer> r1 = r0.LJIIL
                                r0 = 2
                                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                                java.util.ArrayList r1 = (java.util.ArrayList) r1
                                int r0 = r1.indexOf(r0)
                                if (r2 != r0) goto L70
                                android.os.Bundle r5 = new android.os.Bundle
                                r5.<init>()
                                com.ss.android.ugc.aweme.music.uipack.panel.list.MusicPanelContentView r0 = r6.LIZ
                                boolean r0 = r0.LJJIJL
                                if (r0 == 0) goto L6b
                                java.lang.String r1 = "video_edit_page"
                            L31:
                                java.lang.String r0 = "enter_from"
                                r5.putString(r0, r1)
                                java.lang.String r1 = "enter_method"
                                java.lang.String r0 = "edit_page_recommend_favourite"
                                r5.putString(r1, r0)
                                com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService r0 = com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt.LIZ()
                                X.0KyD r4 = r0.LJI()
                                com.ss.android.ugc.aweme.music.uipack.panel.list.MusicPanelContentView r3 = r6.LIZ
                                android.app.Activity r2 = r3.LIZ
                                kotlin.jvm.internal.ALambdaS932S0100000_48 r1 = new kotlin.jvm.internal.ALambdaS932S0100000_48
                                r0 = 284(0x11c, float:3.98E-43)
                                r1.<init>(r3, r0)
                                r4.LIZIZ(r2, r5, r1)
                                com.ss.android.ugc.aweme.music.uipack.panel.list.MusicPanelContentView r0 = r6.LIZ
                                com.ss.android.ugc.aweme.lego.lazy.LazyViewPager r2 = r0.LJIIJ
                                if (r2 == 0) goto L6a
                                java.util.List<java.lang.Integer> r1 = r0.LJIIL
                                int r0 = r0.LJIJJLI
                                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                                java.util.ArrayList r1 = (java.util.ArrayList) r1
                                int r0 = r1.indexOf(r0)
                                r2.setCurrentItem(r0)
                            L6a:
                                return
                            L6b:
                                java.lang.String r1 = "video_shoot_page"
                                goto L31
                            L6e:
                                if (r7 == 0) goto L74
                            L70:
                                int r2 = r7.LIZLLL
                                if (r2 < 0) goto La9
                            L74:
                                com.ss.android.ugc.aweme.music.uipack.panel.list.MusicPanelContentView r0 = r6.LIZ
                                java.util.List<java.lang.Integer> r0 = r0.LJIIL
                                java.util.ArrayList r0 = (java.util.ArrayList) r0
                                int r0 = r0.size()
                                if (r2 >= r0) goto La9
                                com.ss.android.ugc.aweme.music.uipack.panel.list.MusicPanelContentView r1 = r6.LIZ
                                java.util.List<java.lang.Integer> r0 = r1.LJIIL
                                java.util.ArrayList r0 = (java.util.ArrayList) r0
                                java.lang.Object r0 = r0.get(r2)
                                java.lang.Number r0 = (java.lang.Number) r0
                                int r0 = r0.intValue()
                                r1.LJIJJLI = r0
                                com.ss.android.ugc.aweme.music.uipack.panel.list.MusicPanelContentView r0 = r6.LIZ
                                com.ss.android.ugc.aweme.lego.lazy.LazyViewPager r2 = r0.LJIIJ
                                if (r2 == 0) goto La9
                                java.util.List<java.lang.Integer> r1 = r0.LJIIL
                                int r0 = r0.LJIJJLI
                                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                                java.util.ArrayList r1 = (java.util.ArrayList) r1
                                int r0 = r1.indexOf(r0)
                                r2.setCurrentItem(r0)
                            La9:
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.uipack.panel.list.MusicPanelContentView$initTabs$1$5.LIZ(X.0llw, boolean):void");
                        }
                    };
                    StyleTabLayout styleTabLayout4 = this.LJFF;
                    if (styleTabLayout4 != null) {
                        tabAt = styleTabLayout4.getTabAt(0);
                    } else {
                        tabAt = null;
                    }
                    styleTabLayout3.selectTab(tabAt);
                }
                LJIILL();
                if (this.LIZIZ.LJFF()) {
                    LinearLayout linearLayout = this.LJIILIIL;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(0);
                    }
                    LazyViewPager lazyViewPager3 = this.LJIIJ;
                    if (lazyViewPager3 != null) {
                        layoutParams2 = lazyViewPager3.getLayoutParams();
                    }
                    if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.addRule(3, R.id.dbg);
                    }
                }
            }
            C1234190i74.LIZ.LJ().LJIIL(this.LJJJI);
        } else {
            List<InterfaceC2260521DTb<?>> list2 = this.LJIIJJI;
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = ((ArrayList) list2).iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (!(next instanceof ImportMediaListView)) {
                    arrayList2.add(next);
                }
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                ((InterfaceC2260521DTb) it3.next()).refreshData();
            }
        }
        MusicEditMobParams params = this.LJJIL;
        Intrinsics.checkNotNullParameter(params, "params");
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        HashMap map = new HashMap();
        map.put("enter_from", params.LJ.invoke());
        map.put("creation_id", params.LIZ);
        map.put("content_source", params.LIZIZ);
        map.put("content_type", params.LIZLLL);
        map.put("is_multi_content", String.valueOf(params.LJIIJ));
        map.put("shoot_way", params.LIZJ);
        map.put("enter_method", "search_icon");
        map.put("is_teen_mode", params.LJIIIZ);
        c1dqsLJIIJ.onEventV3("music_panel_search_show", map);
    }

    public final void LJIIZILJ(String str, boolean z) {
        String mid;
        MusicBuzModel musicBuzModel;
        Music music;
        int iLLLLLL;
        HotMusicListView hotMusicListView;
        MusicBuzModel musicBuzModelLJI;
        int iLLLLLL2;
        RecentMusicListView recentMusicListView;
        MusicBuzModel musicBuzModelLJI2;
        int iLLLLLL3;
        RecommendMusicListView recommendMusicListView;
        MusicBuzModel musicBuzModelLJI3;
        RecommendMusicListView recommendMusicListView2 = this.LJIIZILJ;
        if (recommendMusicListView2 != null && (iLLLLLL3 = recommendMusicListView2.getAdapter().LLLLLL(str)) >= 0 && (recommendMusicListView = this.LJIIZILJ) != null && (musicBuzModelLJI3 = recommendMusicListView.LJI(iLLLLLL3)) != null) {
            musicBuzModelLJI3.setCollected(z);
        }
        RecentMusicListView recentMusicListView2 = this.LJIJI;
        if (recentMusicListView2 != null && (iLLLLLL2 = recentMusicListView2.getAdapter().LLLLLL(str)) >= 0 && (recentMusicListView = this.LJIJI) != null && (musicBuzModelLJI2 = recentMusicListView.LJI(iLLLLLL2)) != null) {
            musicBuzModelLJI2.setCollected(z);
        }
        HotMusicListView hotMusicListView2 = this.LJIJ;
        if (hotMusicListView2 != null && (iLLLLLL = hotMusicListView2.getAdapter().LLLLLL(str)) >= 0 && (hotMusicListView = this.LJIJ) != null && (musicBuzModelLJI = hotMusicListView.LJI(iLLLLLL)) != null) {
            musicBuzModelLJI.setCollected(z);
        }
        MusicBuzModel musicBuzModel2 = this.LJJIIJZLJL;
        if (musicBuzModel2 != null && (music = musicBuzModel2.getMusic()) != null) {
            mid = music.getMid();
        } else {
            mid = null;
        }
        if (Intrinsics.areEqual(mid, str) && (musicBuzModel = this.LJJIIJZLJL) != null) {
            musicBuzModel.setCollected(z);
        }
    }

    @Override // X.C1DTC
    public final void LIZIZ(View ivCollect, final MusicBuzModel musicBuzModel) {
        boolean zOptBoolean;
        String str;
        String str2;
        int iIntValue;
        String str3;
        String extra;
        Intrinsics.checkNotNullParameter(ivCollect, "ivCollect");
        Activity activity = this.LIZ;
        String str4 = "edit_page_recommend";
        if (!IMusicExternalServiceKt.LIZ().LJI().isLogin()) {
            if (this.LJIJJLI != 0) {
                str4 = "edit_page_recommend_favourite";
            }
            Bundle bundle = new Bundle();
            bundle.putString("enter_from", "video_edit_page");
            bundle.putString("enter_method", str4);
            IMusicExternalServiceKt.LIZ().LJI().LIZIZ(activity, bundle, AFLambdaS397S0000000_39.get$arr$(226));
            return;
        }
        if (musicBuzModel != null) {
            if (!ivCollect.isSelected() && !MusicAbilityServiceImpl.LJ().LIZLLL(musicBuzModel, activity, true)) {
                return;
            }
            ivCollect.setSelected(!ivCollect.isSelected());
            InterfaceC2260471DSw interfaceC2260471DSw = this.LJJ;
            if (interfaceC2260471DSw != null) {
                interfaceC2260471DSw.LJJJI(musicBuzModel, ivCollect.isSelected());
            }
            IMusicInternalService iMusicInternalService = C1234190i74.LIZ;
            Integer numLIZ = iMusicInternalService.LIZJ().LJIILIIL().LIZ();
            int i = this.LJIJJLI;
            if (i == 0) {
                if (!this.LJJIJL) {
                    str4 = "shoot_page_recommend";
                }
            } else if (i == 2) {
                if (this.LJJIJL) {
                    str4 = "edit_page_recommend_favourite";
                } else {
                    str4 = "shoot_page_recommend_favourite";
                }
            } else if (i == 1) {
                if (this.LJJIJL) {
                    str4 = "edit_page_hot";
                } else {
                    str4 = "shoot_page_hot";
                }
            } else if (i == 4) {
                if (this.LJJIJL) {
                    str4 = "edit_page_import";
                } else {
                    str4 = "shoot_page_import";
                }
            } else {
                RecentMusicListView recentMusicListView = this.LJIJI;
                if (recentMusicListView != null) {
                    numLIZ = Integer.valueOf(recentMusicListView.getRecentMusicManager().LIZIZ(musicBuzModel.getMusic().getMid()));
                } else {
                    numLIZ = null;
                }
                if (this.LJJIJL) {
                    str4 = "edit_page_recent";
                } else {
                    str4 = "shoot_page_recent";
                }
            }
            String mid = musicBuzModel.getMusic().getMid();
            String str5 = "";
            if (mid == null) {
                mid = "";
            }
            MusicEditMobParams params = this.LJJIL;
            boolean zIsSelected = ivCollect.isSelected();
            Music music = musicBuzModel.getMusic();
            if (music != null && (extra = music.getExtra()) != null) {
                zOptBoolean = new JSONObject(extra).optBoolean("from_replace_similar", false);
            } else {
                zOptBoolean = false;
            }
            Boolean boolValueOf = Boolean.valueOf(zOptBoolean);
            int i2 = this.LJIJJLI;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            str = "";
                        } else {
                            str = "recent";
                        }
                    } else {
                        str = "favorite";
                    }
                } else {
                    str = "hot";
                }
            } else {
                str = "recommend";
            }
            Intrinsics.checkNotNullParameter(params, "params");
            if (zIsSelected) {
                str2 = "favourite_song";
            } else {
                str2 = "cancel_favourite_song";
            }
            C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
            HashMap map = new HashMap();
            map.put("music_id", mid);
            map.put("enter_from", params.LJ.invoke());
            map.put("mix_type", params.LJFF);
            if (numLIZ != null) {
                iIntValue = numLIZ.intValue();
            } else {
                iIntValue = 0;
            }
            map.put("music_rec_type", String.valueOf(iIntValue));
            map.put("shoot_way", params.LIZJ);
            map.put("creation_id", params.LIZ);
            map.put("content_source", params.LIZIZ);
            map.put("shoot_entrance", "");
            map.put("content_type", params.LIZLLL);
            map.put("enter_method", str4);
            map.put("music_selected_from", str4);
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            map.put("is_similar_music", str3);
            map.put("is_teen_mode", params.LJIIIZ);
            map.put("tab_name", str);
            c1dqsLJIIJ.onEventV3(str2, map);
            boolean zIsSelected2 = ivCollect.isSelected();
            ICollectMusicManager iCollectMusicManagerLJ = iMusicInternalService.LJ();
            String mid2 = musicBuzModel.getMusic().getMid();
            if (mid2 != null) {
                str5 = mid2;
            }
            iCollectMusicManagerLJ.LJIILIIL(str5, zIsSelected2 ? 1 : 0, new InterfaceC538910Ky6() { // from class: X.1DTV
                @Override // X.InterfaceC538910Ky6
                public final void onSuccess(boolean z) throws Resources.NotFoundException {
                    musicBuzModel.setCollected(z);
                    this.LJIIZILJ(musicBuzModel.getMusic().getMid(), z);
                    C1DUZ c1duz = this.LJJII;
                    if (c1duz != null) {
                        c1duz.LIZ(musicBuzModel.getMusic().getMid(), z);
                    }
                    Activity activity2 = this.LIZ;
                    if (activity2 != null) {
                        C2259481DPb.LJ(activity2, z);
                    }
                    CollectMusicListView collectMusicListView = this.LJIJJ;
                    if (collectMusicListView != null) {
                        collectMusicListView.LJIILJJIL(musicBuzModel, z);
                    }
                }

                @Override // X.InterfaceC538910Ky6
                public final void LIZ(Throwable throwable, boolean z) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    Activity activity2 = this.LIZ;
                    if (activity2 != null) {
                        C2259481DPb.LIZLLL(activity2, z, throwable);
                    }
                }
            });
        }
    }

    @Override // X.C1DQD
    public final void LLLLLIL(String str, MusicBuzModel musicBuzModel, String str2) {
        RecentMusicListView recentMusicListView;
        int i = this.LJIJJLI;
        if (i != 0) {
            if (i != 2) {
                if (i == 3 && (recentMusicListView = this.LJIJI) != null) {
                    recentMusicListView.LJIIJJI(str, musicBuzModel);
                    return;
                }
                return;
            }
            CollectMusicListView collectMusicListView = this.LJIJJ;
            if (collectMusicListView == null) {
                return;
            }
            collectMusicListView.LJIIJJI(str, musicBuzModel);
            return;
        }
        RecommendMusicListView recommendMusicListView = this.LJIIZILJ;
        if (recommendMusicListView == null) {
            return;
        }
        recommendMusicListView.LJIIJJI(str, musicBuzModel);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.1DU1] */
    public MusicPanelContentView(Activity mActivity, InterfaceC2260511DTa musicPanelListConfig, Function3 function3) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(musicPanelListConfig, "musicPanelListConfig");
        this.LIZ = mActivity;
        this.LIZIZ = musicPanelListConfig;
        this.LIZJ = function3;
        this.LJIIJJI = new ArrayList();
        this.LJIIL = new ArrayList();
        this.LJJIJ = new ArrayList();
        this.LJJIJIL = true;
        this.LJJIL = new MusicEditMobParams.Builder().LIZ();
        this.LJJIZ = musicPanelListConfig.LIZJ();
        String strLIZ = StyleRecommendTextManager.LIZ(3);
        String str = StyleRecommendTextManager.LJ.get(3);
        this.LJJJ = true ^ Intrinsics.areEqual(strLIZ, str == null ? "" : str);
        this.LJJJI = new InterfaceC538920Ky7() { // from class: X.1DU1
            @Override // X.InterfaceC538920Ky7
            public final void LIZ(String str2, boolean z) {
                this.LIZ.LJIIZILJ(str2, z);
            }
        };
    }
}
