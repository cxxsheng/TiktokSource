package com.ss.android.ugc.aweme.discover.mixfeed.viewholder;

import X.AbstractC868660Xvh;
import X.AbstractC872470Y4k;
import X.C0Y11;
import X.C0Y3E;
import X.C0Y3F;
import X.C0YN4;
import X.C10838045p;
import X.C1184410gom;
import X.C11PG;
import X.C868670Xvi;
import X.C869900Xxh;
import X.C878160YQh;
import X.InterfaceC869960Xxn;
import X.InterfaceC871420Y0j;
import X.InterfaceC871950Y2k;
import X.InterfaceC872040Y2t;
import X.InterfaceC872300Y3t;
import X.InterfaceC886250Yiy;
import X.InterfaceC887490Yky;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS58S0100000_21;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Url;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.GameCenterServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.alading.video.SearchVideoItemDelegate;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchGameWeakCardViewHolder;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.api.PopularRecommendEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchGameWeakCardViewHolder extends AbstractC872470Y4k implements InterfaceC887490Yky, InterfaceC886250Yiy, InterfaceC869960Xxn {
    public static final /* synthetic */ int B = 0;
    public InterfaceC871420Y0j A;

    /* renamed from: m, reason: collision with root package name */
    public SearchMixFeed f9449m;
    public Aweme n;
    public List<? extends Aweme> o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final RotateAnimation f9450t;
    public Map<String, String> u;
    public SearchResultParam v;
    public int w;
    public boolean x;
    public boolean y;
    public C868670Xvi z;

    /* loaded from: classes16.dex */
    public interface GameMonitorApi {
        @GET
        Call<String> monitor(@Url String str);
    }

    @Override // X.InterfaceC886250Yiy
    public final void LLLIIL() {
    }

    @Override // X.InterfaceC886250Yiy
    public final Aweme getAwemeInfo() {
        return null;
    }

    @Override // X.InterfaceC886250Yiy
    public final boolean isAttached() {
        return false;
    }

    @Override // X.InterfaceC886250Yiy
    public final SearchResultParam LJJ() {
        return this.v;
    }

    @Override // X.InterfaceC886250Yiy
    public final int LJIIZILJ() {
        return getLayoutPosition();
    }

    public final TextView A2() {
        return (TextView) this.s.getValue();
    }

    public final View D2() {
        return (View) this.r.getValue();
    }

    @Override // X.InterfaceC887490Yky
    public final void LLLLZIL() {
        C869900Xxh.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.otl));
    }

    public static JSONObject x2() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", "general_search");
        jSONObject.put("from_source", "search_aladdin");
        jSONObject.put("from_source_v2", "search_aladdin");
        jSONObject.put("page_name", "search_aladdin");
        jSONObject.put("product_type", "search_union");
        return jSONObject;
    }

    public final String C2() {
        String str = this.u.get("monitor_info");
        if (str != null) {
            String strOptString = new JSONObject(str).optString("open_game_url");
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() > 0) {
                return strOptString;
            }
            return null;
        }
        return null;
    }

    public final void H2() {
        ((View) this.p.getValue()).setVisibility(8);
        ((View) this.q.getValue()).setVisibility(8);
        D2().setVisibility(0);
        D2().startAnimation(this.f9450t);
    }

    public final void I2() {
        ((View) this.p.getValue()).setVisibility(0);
        ((View) this.q.getValue()).setVisibility(8);
        D2().setVisibility(8);
        D2().clearAnimation();
    }

    public final void J2() {
        ((View) this.p.getValue()).setVisibility(8);
        ((View) this.q.getValue()).setVisibility(0);
        D2().setVisibility(8);
        D2().clearAnimation();
    }

    public final String z2() {
        if (!this.y) {
            return "view";
        }
        int i = this.w;
        if (i != 0) {
            if (i != 3) {
                if (i != 6) {
                    if (i != 7) {
                        return null;
                    }
                    return "update";
                }
                return "open";
            }
            return "install";
        }
        return "download";
    }

    @Override // X.InterfaceC869960Xxn
    public final void LLZZZZ(InterfaceC871420Y0j interfaceC871420Y0j) {
        this.A = interfaceC871420Y0j;
    }

    @Override // X.AbstractC872470Y4k, X.InterfaceC872110Y3a
    public final void LJLJLLL(long j) {
        super.LJLJLLL(j);
        InterfaceC872040Y2t core = this.h.getCore();
        if (core != null) {
            core.LJJLIIIJLJLI();
        }
    }

    public static JSONObject w2(Map map) {
        String str;
        String str2 = (String) map.get("enable_cps");
        if (str2 != null && Boolean.parseBoolean(str2) && (str = (String) map.get("action_info")) != null && F2(map)) {
            return new JSONObject(str);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        JSONObject jSONObjectW2 = w2(this.u);
        if (jSONObjectW2 != null) {
            GameCenterServiceImpl.LIZIZ().subscribe(i2(), jSONObjectW2, x2(), new C11PG() { // from class: X.0YMk
                @Override // X.C11PG
                public final void LIZ(C11QX gameDownloadInfo) {
                    Intrinsics.checkNotNullParameter(gameDownloadInfo, "gameDownloadInfo");
                    SearchGameWeakCardViewHolder searchGameWeakCardViewHolder = this.LIZ;
                    searchGameWeakCardViewHolder.getClass();
                    int i = gameDownloadInfo.LIZ;
                    searchGameWeakCardViewHolder.w = i;
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i != 6) {
                                        if (i == 7) {
                                            searchGameWeakCardViewHolder.x = true;
                                            TextView textViewA2 = searchGameWeakCardViewHolder.A2();
                                            if (textViewA2 != null) {
                                                textViewA2.setText(searchGameWeakCardViewHolder.getContext().getString(R.string.__res_0x7f1178de));
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    TextView textViewA22 = searchGameWeakCardViewHolder.A2();
                                    if (textViewA22 == null) {
                                        return;
                                    }
                                    textViewA22.setText(searchGameWeakCardViewHolder.getContext().getString(R.string.__res_0x7f1178da));
                                    return;
                                }
                                TextView textViewA23 = searchGameWeakCardViewHolder.A2();
                                if (textViewA23 == null) {
                                    return;
                                }
                                textViewA23.setText(searchGameWeakCardViewHolder.getContext().getString(R.string.__res_0x7f1178d9));
                                return;
                            }
                            TextView textViewA24 = searchGameWeakCardViewHolder.A2();
                            if (textViewA24 == null) {
                                return;
                            }
                            textViewA24.setText(searchGameWeakCardViewHolder.getContext().getString(R.string.__res_0x7f1178d5));
                            return;
                        }
                        long j = gameDownloadInfo.LIZIZ;
                        if (j == 0) {
                            if (searchGameWeakCardViewHolder.x) {
                                TextView textViewA25 = searchGameWeakCardViewHolder.A2();
                                if (textViewA25 == null) {
                                    return;
                                }
                                textViewA25.setText(searchGameWeakCardViewHolder.getContext().getString(R.string.__res_0x7f1178de));
                                return;
                            }
                            TextView textViewA26 = searchGameWeakCardViewHolder.A2();
                            if (textViewA26 == null) {
                                return;
                            }
                            textViewA26.setText(searchGameWeakCardViewHolder.getContext().getString(R.string.__res_0x7f1178d7));
                            return;
                        }
                        int i2 = (int) ((gameDownloadInfo.LIZJ / j) * 100);
                        TextView textViewA27 = searchGameWeakCardViewHolder.A2();
                        if (textViewA27 == null) {
                            return;
                        }
                        String string = searchGameWeakCardViewHolder.getContext().getString(R.string.__res_0x7f1178d8);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(i2), "%"}, 2));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        textViewA27.setText(str);
                        return;
                    }
                    searchGameWeakCardViewHolder.x = false;
                    TextView textViewA28 = searchGameWeakCardViewHolder.A2();
                    if (textViewA28 == null) {
                        return;
                    }
                    textViewA28.setText(searchGameWeakCardViewHolder.getContext().getString(R.string.__res_0x7f1178d7));
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1184410gom.LIZJ(itemView);
        C878160YQh.LIZ.LIZ(null);
        JSONObject jSONObjectW2 = w2(this.u);
        if (jSONObjectW2 != null) {
            GameCenterServiceImpl.LIZIZ().unSubscribe(i2(), jSONObjectW2, x2());
        }
    }

    public static boolean F2(Map map) {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        CharSequence charSequence4 = (CharSequence) map.get("developer");
        if (charSequence4 == null || charSequence4.length() == 0 || (charSequence = (CharSequence) map.get("version")) == null || charSequence.length() == 0 || (charSequence2 = (CharSequence) map.get("package_permission_schema")) == null || charSequence2.length() == 0 || (charSequence3 = (CharSequence) map.get("privacy_policy_schema")) == null || charSequence3.length() == 0) {
            return false;
        }
        return true;
    }

    public final void G2(final String str) {
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(itemMobParamLJJJIL);
        searchResultClickMobEvent.LJJLIIIJL(itemMobParamLJJJIL.LJIILLIIL);
        searchResultClickMobEvent.LJJLIIIJ(itemMobParamLJJJIL.LJIILJJIL);
        searchResultClickMobEvent.LJJLL(itemMobParamLJJJIL.LJIIL);
        searchResultClickMobEvent.LJLI(itemMobParamLJJJIL.LJIL.invoke(this.n));
        searchResultClickMobEvent.LJJZ(itemMobParamLJJJIL.LJFF);
        searchResultClickMobEvent.LJJLIIJ(Integer.valueOf(itemMobParamLJJJIL.LJIIZILJ));
        searchResultClickMobEvent.LJJIJIIJI(itemMobParamLJJJIL.LJII);
        searchResultClickMobEvent.LJLLI(ProfileManager.VERSION);
        searchResultClickMobEvent.LJZ(itemMobParamLJJJIL.LJJIIZI);
        searchResultClickMobEvent.LJJI("aladdin_button_type", str);
        if (this.y) {
            searchResultClickMobEvent.LJJI("is_joint_operation", ProfileManager.VERSION);
        } else {
            searchResultClickMobEvent.LJJI("is_joint_operation", "0");
        }
        Intrinsics.checkNotNull(searchResultClickMobEvent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent");
        searchResultClickMobEvent.post();
        Worker.postWorker(new Runnable() { // from class: X.0YMl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                SearchGameWeakCardViewHolder searchGameWeakCardViewHolder = this.a;
                String str2 = str;
                searchGameWeakCardViewHolder.u2(jSONObject);
                jSONObject.put("aladdin_button_type", str2);
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("gc_search_result_click", jSONObject, "com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchGameWeakCardViewHolder", "com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchGameWeakCardViewHolder$mobClickForGame$1", "run", "()V", "0");
            }
        });
    }

    public final void K2(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        this.y = z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dho);
        int i5 = 8;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dhn);
        if (z) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(i2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.gd8);
        if (z) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(i3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ge2);
        if (z) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(i4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.evi);
        if (z) {
            i5 = 0;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(i5);
    }

    public final void u2(JSONObject jSONObject) throws JSONException {
        String str;
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        jSONObject.put("game_id", ((LinkedHashMap) this.u).get("uni_game_id"));
        jSONObject.put("game_name", ((LinkedHashMap) this.u).get("name"));
        jSONObject.put("params_for_special", "game_platform");
        jSONObject.put("target_app_id", "2210");
        jSONObject.put("token_type", itemMobParamLJJJIL.LJJIIZI);
        jSONObject.put("search_id", itemMobParamLJJJIL.LJIIL);
        jSONObject.put("search_keyword", itemMobParamLJJJIL.LJFF);
        jSONObject.put("rank", String.valueOf(itemMobParamLJJJIL.LJIIZILJ));
        jSONObject.put("enter_from", "general_search");
        if (this.y) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("is_joint_operation", str);
        jSONObject.put("button_type", z2());
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v2(com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed r21, com.ss.android.ugc.aweme.search.mob.ItemMobParam r22, com.ss.android.ugc.aweme.search.model.SearchResultParam r23) {
        /*
            Method dump skipped, instructions count: 1362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchGameWeakCardViewHolder.v2(com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed, com.ss.android.ugc.aweme.search.mob.ItemMobParam, com.ss.android.ugc.aweme.search.model.SearchResultParam):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r1v14, types: [X.0Xvi] */
    public SearchGameWeakCardViewHolder(View itemView, SearchVideoView videoView, SmartImageView coverView, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C0Y11 c0y11) {
        C0Y3E c0y3e;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        Intrinsics.checkNotNullParameter(coverView, "coverView");
        View viewLIZLLL = C0YN4.LIZLLL(itemView);
        super(viewLIZLLL, videoView, coverView, interfaceC872300Y3t, c0y11, new SearchVideoItemDelegate(videoView, coverView, interfaceC872300Y3t, a0Var, c0y11, viewLIZLLL));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 400));
        this.p = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 399));
        this.q = lazy2;
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 398));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 409));
        this.u = new LinkedHashMap();
        C10838045p c10838045p = new C10838045p((int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 4.0f));
        SearchVideoView searchVideoView = this.h;
        searchVideoView.setOutlineProvider(c10838045p);
        searchVideoView.setClipToOutline(true);
        SmartImageView smartImageView = this.i;
        smartImageView.setOutlineProvider(c10838045p);
        smartImageView.setClipToOutline(true);
        final SearchVideoDataProvider dataProvider = videoView.getDataProvider();
        if (dataProvider != null) {
            C0Y3F[] c0y3fArr = new C0Y3F[1];
            C868670Xvi c868670Xvi = this.z;
            C868670Xvi c868670Xvi2 = c868670Xvi;
            if (c868670Xvi == null) {
                ?? r1 = new AbstractC868660Xvh(dataProvider) { // from class: X.0Xvi
                    @Override // X.AbstractC868660Xvh
                    public final void LIZ(C871930Y2i status) {
                        Intrinsics.checkNotNullParameter(status, "status");
                        int i = status.LIZJ;
                        if (i != 0) {
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 4) {
                                        if (i != 6) {
                                            if (i != 8) {
                                                if (i == 11) {
                                                    this.J2();
                                                    InterfaceC871420Y0j interfaceC871420Y0j = this.A;
                                                    if (interfaceC871420Y0j != null) {
                                                        interfaceC871420Y0j.onEvent(PopularRecommendEvent.RESUME_PLAY, null);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                            if (status.LIZLLL) {
                                                this.H2();
                                                return;
                                            } else {
                                                this.J2();
                                                return;
                                            }
                                        }
                                        InterfaceC871420Y0j interfaceC871420Y0j2 = this.A;
                                        if (interfaceC871420Y0j2 == null) {
                                            return;
                                        }
                                        interfaceC871420Y0j2.onEvent(PopularRecommendEvent.PLAY_COMPLETED, null);
                                        return;
                                    }
                                    this.I2();
                                    InterfaceC871420Y0j interfaceC871420Y0j3 = this.A;
                                    if (interfaceC871420Y0j3 == null) {
                                        return;
                                    }
                                    interfaceC871420Y0j3.onEvent(PopularRecommendEvent.PAUSE_PLAY, null);
                                    return;
                                }
                                this.H2();
                                return;
                            }
                            this.I2();
                            return;
                        }
                        this.J2();
                        InterfaceC871420Y0j interfaceC871420Y0j4 = this.A;
                        if (interfaceC871420Y0j4 == null) {
                            return;
                        }
                        interfaceC871420Y0j4.onEvent(PopularRecommendEvent.RENDER_FIRST_FRAME, null);
                    }
                };
                this.z = r1;
                c868670Xvi2 = r1;
            }
            c0y3fArr[0] = c868670Xvi2;
            dataProvider.LIZ(c0y3fArr);
        }
        LJJLL(new C0Y3E(dataProvider, this.h));
        InterfaceC871950Y2k interfaceC871950Y2kLJJJJL = LJJJJL();
        if ((interfaceC871950Y2kLJJJJL instanceof C0Y3E) && (c0y3e = (C0Y3E) interfaceC871950Y2kLJJJJL) != null) {
            c0y3e.c = new ACListenerS58S0100000_21(this, 38);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.jr2), new ACListenerS58S0100000_21(this, 39));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) lazy.getValue(), new ACListenerS42S0100000_4(this, 230));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) lazy2.getValue(), new ACListenerS42S0100000_4(this, 231));
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 359.0f, 1, 0.5f, 1, 0.5f);
        this.f9450t = rotateAnimation;
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        rotateAnimation.setDuration(1000L);
    }
}
