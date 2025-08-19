package com.ss.android.ugc.aweme.choosemusic.fragment;

import X.C0MDN;
import X.C0XDY;
import X.C0XNL;
import X.C0ZG6;
import X.C0ZGF;
import X.C1234190i74;
import X.C1281390jLC;
import X.C1333640khT;
import X.C1344750kzO;
import X.C1DMG;
import X.C1DNK;
import X.C1DNL;
import X.C1DNQ;
import X.C1DNW;
import X.C1DNX;
import X.C1DOR;
import X.C1DQ2;
import X.C1DQ8;
import X.C1DQO;
import X.C20306014Qt;
import X.C2258741DMf;
import X.C2258941DMz;
import X.C2258991DNe;
import X.C2259001DNf;
import X.C2259101DNp;
import X.C2259131DNs;
import X.C2259481DPb;
import X.C384270EvG;
import X.C432510Gqs;
import X.C545800LLz;
import X.C680410Qfk;
import X.C817760Vvn;
import X.InterfaceC2258711DMc;
import X.InterfaceC2258731DMe;
import X.InterfaceC2258751DMg;
import X.InterfaceC2258911DMw;
import X.InterfaceC2259511DPe;
import X.InterfaceC2259521DPf;
import X.InterfaceC706000Rfv;
import Y.ACListenerS53S0100000_16;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.scene.Scene;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryFragment;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicFragment;
import com.ss.android.ugc.aweme.choosemusic.model.data.MusicListRepository;
import com.ss.android.ugc.aweme.choosemusic.view.SearchMusicIntermediateView;
import com.ss.android.ugc.aweme.choosemusic.view.SearchMusicIntermediateWrapper;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.biz.MusicPlayerV2;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest;
import com.ss.android.ugc.aweme.music.choosemusic.history.MusicSearchHistory;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.PromotedMusicTagStruct;
import com.ss.android.ugc.aweme.music.new_model.From;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.player.StaticMusicPlayerV2;
import com.ss.android.ugc.aweme.music.uipack.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.music.uipack.adapter.ChooseMusicRapidAdapter;
import com.ss.android.ugc.aweme.music.uipack.adapter.bean.TabBean;
import com.ss.android.ugc.aweme.music.uipack.adapter.viewholder.ChooseMusicGeneralViewHolder;
import com.ss.android.ugc.aweme.music.uipack.panel.cut.MusicTrimPanelView;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.music.SearchChooseMusicExtraInfo;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class ChooseMusicFragment extends Fragment implements InterfaceC2258911DMw, C1DQ8, SceneInterface {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f8894J = 0;
    public boolean A;
    public SearchMusicIntermediateWrapper B;
    public final Lazy C;
    public final C1DNL D;
    public C1DNK E;
    public final C1DNQ F;
    public int G;
    public final Lazy H;
    public final Lazy I;
    public RecyclerView d;
    public ConstraintLayout e;
    public FrameLayout f;
    public View g;
    public EditText h;
    public ImageView j;
    public DuxTextView k;
    public DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public View f8895m;
    public DoubleBallLoadingDialog n;
    public FragmentManager p;
    public ChooseMusicRequest s;
    public MusicPlayerV2 u;
    public int v;
    public boolean w;
    public final ChooseMusicGeneralViewHolder.StyleConfig x;
    public final Lazy y;
    public final C2258741DMf z;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 155));
    public final C1DQO o = new C1DQO();
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 55));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(62));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f8896t = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 56));

    @Override // X.C1DQ8
    public final void LJJIFFI() {
    }

    @Override // X.C1DQ8
    public final void LJJII() {
    }

    @Override // X.C1DQ8
    public final void LJL() {
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/choosemusic/fragment/ChooseMusicFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ChooseMusicFragment";
    }

    @Override // X.C1DQ8
    public final void onPrepared() {
    }

    @Override // X.C1DQ8
    public final void onPlayCompleted() throws Resources.NotFoundException {
        XV(this, true, 2);
    }

    public final InterfaceC2258751DMg BV() {
        return (InterfaceC2258751DMg) this.C.getValue();
    }

    public final DmtStatusView CV() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtStatusView) value;
    }

    public final View EV() {
        View view = this.g;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mSearchBlank");
        return null;
    }

    public final DuxTextView FV() {
        DuxTextView duxTextView = this.k;
        if (duxTextView != null) {
            return duxTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mSearchCancel");
        return null;
    }

    public final EditText GV() {
        EditText editText = this.h;
        if (editText != null) {
            return editText;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mSearchEditView");
        return null;
    }

    public final ChooseMusicRequest IV() {
        ChooseMusicRequest chooseMusicRequest = this.s;
        if (chooseMusicRequest != null) {
            return chooseMusicRequest;
        }
        Intrinsics.throwUninitializedPropertyAccessException("request");
        return null;
    }

    public final C2259131DNs JV() {
        return (C2259131DNs) this.q.getValue();
    }

    public final ChooseMusicDataModel KV() {
        return (ChooseMusicDataModel) this.f8896t.getValue();
    }

    public final ChooseMusicRapidAdapter wV() {
        return (ChooseMusicRapidAdapter) this.y.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        View view = getView();
        if (view != null) {
            KeyboardUtils.LIZ(getViewLifecycleOwner(), view, this.z);
        }
    }

    @Override // X.InterfaceC2258911DMw
    public final void qU() throws Resources.NotFoundException {
        KV();
        KV().f = null;
        ChooseMusicDataModel chooseMusicDataModelKV = KV();
        ChooseMusicDataModel.CurMusicFrom curMusicFrom = ChooseMusicDataModel.CurMusicFrom.Unknown;
        chooseMusicDataModelKV.getClass();
        Intrinsics.checkNotNullParameter(curMusicFrom, "<set-?>");
        XV(this, false, 3);
    }

    public final void uV() {
        GV().performClick();
        SearchMusicIntermediateWrapper searchMusicIntermediateWrapper = this.B;
        if (searchMusicIntermediateWrapper != null) {
            searchMusicIntermediateWrapper.setFromChooseMusicPage(false);
        }
        KV().M = "icon";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        this.w = false;
        if (this.A) {
            return;
        }
        boolean zLIZIZ = C545800LLz.LIZIZ(getContext());
        this.A = zLIZIZ;
        if (zLIZIZ) {
            KV().ll1(false);
            KV().al1();
            wV().LLLLJI();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1DMX] */
    public final void VV() {
        C1DNK c1dnkS;
        Fragment fragment;
        FragmentManager fragmentManager = this.p;
        if (fragmentManager != null && fragmentManager.findFragmentById(R.id.ixt) == null) {
            ChooseMusicGeneralViewHolder.StyleConfig styleConfig = new ChooseMusicGeneralViewHolder.StyleConfig();
            styleConfig.setHasUseNumber(true);
            styleConfig.setHasLyric(true);
            styleConfig.setHasTag(true);
            styleConfig.or(this.x);
            SearchChooseMusicExtraInfo searchChooseMusicExtraInfoLIZ = C1DNX.LIZ(styleConfig, IV(), null);
            ISearchService iSearchService = (ISearchService) ServiceManagerExt.getOrNull(ISearchService.class);
            if (iSearchService != null) {
                c1dnkS = iSearchService.S(searchChooseMusicExtraInfoLIZ);
            } else {
                c1dnkS = null;
            }
            this.E = c1dnkS;
            if (c1dnkS != null && (fragment = c1dnkS.getFragment()) != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                fragmentTransactionBeginTransaction.add(R.id.ixt, fragment);
                fragmentTransactionBeginTransaction.addToBackStack(null);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
            C1DNK c1dnk = this.E;
            if (c1dnk != null) {
                c1dnk.tL(this.F);
            }
            C1DNK c1dnk2 = this.E;
            if (c1dnk2 != 0) {
                c1dnk2.L4(new C0ZG6() { // from class: X.1DMX
                    @Override // X.C0ZG6
                    public final void LIZ(String keyword) {
                        InterfaceC2258751DMg interfaceC2258751DMgBV;
                        SearchMusicIntermediateView searchMusicIntermediateView;
                        Intrinsics.checkNotNullParameter(keyword, "keyword");
                        SearchMusicIntermediateWrapper searchMusicIntermediateWrapper = this.LIZ.B;
                        if (searchMusicIntermediateWrapper != null) {
                            searchMusicIntermediateWrapper.setLastKeyWordInEditText(keyword);
                        }
                        this.LIZ.GV().setText(keyword);
                        SearchMusicIntermediateWrapper searchMusicIntermediateWrapper2 = this.LIZ.B;
                        if (searchMusicIntermediateWrapper2 != null && (searchMusicIntermediateView = searchMusicIntermediateWrapper2.i) != null) {
                            AbstractC2239811Cem searchHistoryManager = searchMusicIntermediateView.getSearchHistoryManager();
                            MusicSearchHistory musicSearchHistory = new MusicSearchHistory(StringsKt__StringsKt.trim((CharSequence) keyword).toString());
                            ((ArrayList) searchHistoryManager.LJFF).remove(musicSearchHistory);
                            ((ArrayList) searchHistoryManager.LJFF).add(0, musicSearchHistory);
                            if (searchHistoryManager.LIZ > 0 && ((ArrayList) searchHistoryManager.LJFF).size() > searchHistoryManager.LIZ) {
                                ((ArrayList) searchHistoryManager.LJFF).remove(r1.size() - 1);
                            }
                            searchHistoryManager.LJI();
                        }
                        if (C2259101DNp.LIZIZ(this.LIZ.BV()) && (interfaceC2258751DMgBV = this.LIZ.BV()) != null) {
                            interfaceC2258751DMgBV.sendEvent("awe_search_music_dynamic_history_reload", null);
                        }
                    }
                });
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, Resources.NotFoundException, SecurityException {
        InterfaceC2258751DMg interfaceC2258751DMgBV;
        super.onPause();
        EditText editTextGV = GV();
        if (editTextGV != null) {
            editTextGV.clearFocus();
        }
        EditText editTextGV2 = GV();
        if (editTextGV2 != null) {
            editTextGV2.setFocusable(true);
        }
        EditText editTextGV3 = GV();
        if (editTextGV3 != null) {
            editTextGV3.setFocusableInTouchMode(false);
        }
        if (KV().d != null) {
            ChooseMusicDataModel chooseMusicDataModelKV = KV();
            MusicBuzModel musicBuzModel = chooseMusicDataModelKV.d;
            if (musicBuzModel != null && !Intrinsics.areEqual(chooseMusicDataModelKV.f, musicBuzModel)) {
                chooseMusicDataModelKV.f = chooseMusicDataModelKV.d;
            }
        } else {
            KV();
        }
        XV(this, false, 1);
        if (C2259101DNp.LIZIZ(BV()) && (interfaceC2258751DMgBV = BV()) != null) {
            interfaceC2258751DMgBV.sendEvent("viewDisappeared", null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.1DMf] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.1DNL] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.1DNQ] */
    public ChooseMusicFragment() {
        ChooseMusicGeneralViewHolder.StyleConfig styleConfig = new ChooseMusicGeneralViewHolder.StyleConfig();
        styleConfig.setHasCut(true);
        this.x = styleConfig;
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 53));
        this.z = new C0XDY() { // from class: X.1DMf
            public boolean LIZ;

            @Override // X.C0XDY
            public final void onHide() {
                if (!this.LIZ) {
                    return;
                }
                SearchMusicIntermediateWrapper searchMusicIntermediateWrapper = this.LIZIZ.B;
                if (searchMusicIntermediateWrapper != null) {
                    EditText editText = searchMusicIntermediateWrapper.e;
                    if (editText != null) {
                        editText.clearFocus();
                    }
                    EditText editText2 = searchMusicIntermediateWrapper.e;
                    if (editText2 != null) {
                        editText2.setSelection(0);
                    }
                }
                this.LIZ = false;
            }

            @Override // X.C0XDY
            public final void onShow() {
                EditText editText;
                if (this.LIZ) {
                    return;
                }
                SearchMusicIntermediateWrapper searchMusicIntermediateWrapper = this.LIZIZ.B;
                if (searchMusicIntermediateWrapper != null && (editText = searchMusicIntermediateWrapper.e) != null) {
                    editText.requestFocus();
                }
                this.LIZ = true;
            }
        };
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 54));
        this.D = new InterfaceC2258711DMc() { // from class: X.1DNL
            @Override // X.InterfaceC2258711DMc
            public final void DR() {
                this.a.aU(0);
                C1DNK c1dnk = this.a.E;
                if (c1dnk != null) {
                    c1dnk.onHide();
                }
            }

            @Override // X.InterfaceC2258711DMc
            public final void onClear() throws JSONException {
                this.a.aU(8);
                this.a.KV().ml1(ChooseMusicDataModel.SearchState.SearchIntermediateHistoryState);
                C1DNK c1dnk = this.a.E;
                if (c1dnk != null) {
                    c1dnk.onHide();
                }
            }

            @Override // X.InterfaceC2258711DMc
            public final void onCancel() throws JSONException {
                this.a.aU(8);
                this.a.KV().ml1(ChooseMusicDataModel.SearchState.DiscoveryState);
                this.a.KV().jl1().setValue(Boolean.TRUE);
                C1DNK c1dnk = this.a.E;
                if (c1dnk != null) {
                    c1dnk.onHide();
                }
                C1234190i74.LIZ.LJFF().LJJJIL(this.a.IV().getCreationId(), this.a.IV().getContentType(), this.a.IV().getContentSource(), this.a.IV().getShootWay(), this.a.IV().getEnterFrom(), "change_music_page");
            }

            @Override // X.InterfaceC2258711DMc
            public final void onExit() {
                this.a.KV().fl1().postValue(Boolean.TRUE);
                C1234190i74.LIZ.LJFF().LJJJIL(this.a.IV().getCreationId(), this.a.IV().getContentType(), this.a.IV().getContentSource(), this.a.IV().getShootWay(), this.a.IV().getEnterFrom(), "music_panel");
            }

            @Override // X.InterfaceC2258711DMc
            public final void yJ() throws JSONException {
                ChooseMusicRequest chooseMusicRequest = this.a.IV();
                Intrinsics.checkNotNullParameter(chooseMusicRequest, "chooseMusicRequest");
                NewMusicDiscoveryFragment newMusicDiscoveryFragment = new NewMusicDiscoveryFragment();
                Bundle bundle = new Bundle();
                bundle.putSerializable(ChooseMusicRequest.class.getName(), chooseMusicRequest);
                newMusicDiscoveryFragment.setArguments(bundle);
                FragmentTransaction fragmentTransactionBeginTransaction = this.a.getParentFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.alpha_50_short_reverse, R.anim.alpha_50_short, R.anim.alpha_50_short_reverse, R.anim.alpha_50_short);
                fragmentTransactionBeginTransaction.add(R.id.hkp, newMusicDiscoveryFragment);
                fragmentTransactionBeginTransaction.addToBackStack("goToNewDiscoveryPage()");
                fragmentTransactionBeginTransaction.commit();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("page_name", "search_discovery");
                InterfaceC2258751DMg interfaceC2258751DMgBV = this.a.BV();
                if (interfaceC2258751DMgBV != null) {
                    interfaceC2258751DMgBV.sendEvent("music_search_notify_change", jSONObject);
                }
            }

            @Override // X.InterfaceC2258711DMc
            public final void tz() throws JSONException {
                this.a.aU(8);
                this.a.KV().ml1(ChooseMusicDataModel.SearchState.DiscoveryState);
                this.a.KV().jl1().setValue(Boolean.TRUE);
                this.a.KV().M = "more";
                C1DNK c1dnk = this.a.E;
                if (c1dnk != null) {
                    c1dnk.onHide();
                }
                C1234190i74.LIZ.LJFF().LJIIJJI(this.a.IV().getCreationId(), this.a.IV().getShootWay(), this.a.IV().getEnterFrom(), this.a.IV().getPosition(), this.a.IV().isPhotoMode(), this.a.IV().getDraftId(), this.a.IV().getLabel(), this.a.IV().getContentSource(), this.a.IV().getContentType(), this.a.IV().isMultiContent());
            }

            @Override // X.InterfaceC2258711DMc
            public final void D5(String text, String searchType) throws JSONException {
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(searchType, "searchType");
                this.a.aU(0);
                this.a.KV().ml1(ChooseMusicDataModel.SearchState.SearchResultState);
                ChooseMusicFragment chooseMusicFragment = this.a;
                C1DNK c1dnk = chooseMusicFragment.E;
                if (c1dnk != null) {
                    c1dnk.fL(text, searchType, null, chooseMusicFragment.KV().L, this.a.KV().M);
                }
                this.a.KV().L = "others";
            }
        };
        this.F = new C0ZGF() { // from class: X.1DNQ
            @Override // X.C0ZGF
            public final void LIZ(MusicModel model, final C1DO7 callback, String str, Map<String, Object> musicExtraParams) {
                JSONObject jSONObject;
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(musicExtraParams, "musicExtraParams");
                ChooseMusicFragment chooseMusicFragment = this.LIZ;
                Object obj = ((LinkedHashMap) musicExtraParams).get("logExtra");
                if (obj instanceof JSONObject) {
                    jSONObject = (JSONObject) obj;
                } else {
                    jSONObject = null;
                }
                chooseMusicFragment.PV(C1344740kzN.LJ(model, null, jSONObject), ChooseMusicDataModel.CurMusicFrom.Search, new C1DO3() { // from class: X.1DNP
                    @Override // X.C1DO3
                    public final void onCancel() {
                        callback.onCancel();
                    }

                    @Override // X.C1DO3
                    public final void LIZ(int i, boolean z) {
                        callback.LIZ();
                    }
                }, str, null);
            }

            @Override // X.C0ZGF
            public final void LIZIZ(MusicModel musicModel, String str, int i, LogPbBean logPbBean, String str2, Map<String, Object> musicExtraParams) {
                JSONObject jSONObject;
                Intrinsics.checkNotNullParameter(musicModel, "musicModel");
                Intrinsics.checkNotNullParameter(musicExtraParams, "musicExtraParams");
                ChooseMusicFragment chooseMusicFragment = this.LIZ;
                Object obj = ((LinkedHashMap) musicExtraParams).get("logExtra");
                if (obj instanceof JSONObject) {
                    jSONObject = (JSONObject) obj;
                } else {
                    jSONObject = null;
                }
                chooseMusicFragment.TV(C1344740kzN.LJ(musicModel, str, jSONObject), ChooseMusicDataModel.CurMusicFrom.Search, Integer.valueOf(i), logPbBean, str2, null);
            }
        };
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 154));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 156));
    }

    @Override // X.C1DQ8
    public final void LJ() throws Resources.NotFoundException {
        String mid;
        Music music;
        MusicBuzModel musicBuzModel = KV().d;
        if (musicBuzModel != null) {
            int i = C2258991DNe.LIZ[KV().e.ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        C1DOR c1dorLLLLLJIL = wV().LLLLLJIL(musicBuzModel);
                        if (c1dorLLLLLJIL != null) {
                            c1dorLLLLLJIL.O(false, true);
                        }
                        wV().n = musicBuzModel;
                        return;
                    }
                    return;
                }
                String mid2 = musicBuzModel.getMusic().getMid();
                MusicBuzModel musicBuzModel2 = JV().LJIIJ;
                ImageView imageView = null;
                if (musicBuzModel2 != null && (music = musicBuzModel2.getMusic()) != null) {
                    mid = music.getMid();
                } else {
                    mid = null;
                }
                if (!Intrinsics.areEqual(mid2, mid)) {
                    return;
                }
                ImageView imageView2 = JV().LJ;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mIvMusicUseStatus");
                } else {
                    imageView = imageView2;
                }
                imageView.setImageResource(R.drawable.__res_0x7f0829d4);
                return;
            }
            ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolderLLLLLILLIL = wV().LLLLLILLIL(musicBuzModel);
            if (chooseMusicGeneralViewHolderLLLLLILLIL != null) {
                chooseMusicGeneralViewHolderLLLLLILLIL.O(false, true);
            }
            wV().n = musicBuzModel;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        MusicPlayerV2 musicPlayerV2;
        super.onDestroy();
        ChooseMusicDataModel chooseMusicDataModelKV = KV();
        C2259001DNf c2259001DNf = chooseMusicDataModelKV.j;
        c2259001DNf.LJFF = null;
        c2259001DNf.LJI = null;
        TabBean tabBean = chooseMusicDataModelKV.k;
        TabBean.TabItem tabItem = TabBean.TabItem.RECOMMEND;
        tabBean.getClass();
        Intrinsics.checkNotNullParameter(tabItem, "<set-?>");
        tabBean.LIZ = tabItem;
        chooseMusicDataModelKV.n.LIZLLL = null;
        ((LiveData) chooseMusicDataModelKV.x.getValue()).setValue(null);
        chooseMusicDataModelKV.cl1().setValue(null);
        ((LiveData) chooseMusicDataModelKV.z.getValue()).setValue(null);
        ((LiveData) chooseMusicDataModelKV.B.getValue()).setValue(null);
        chooseMusicDataModelKV.il1().setValue(null);
        chooseMusicDataModelKV.fl1().setValue(null);
        chooseMusicDataModelKV.jl1().setValue(null);
        if (!this.w && (musicPlayerV2 = this.u) != null) {
            musicPlayerV2.LJII();
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            KV().el1().removeObservers(activity);
        }
        if (this.r.getValue() instanceof MusicTrimPanelView) {
            InterfaceC706000Rfv interfaceC706000Rfv = (InterfaceC706000Rfv) this.r.getValue();
            Intrinsics.checkNotNull(interfaceC706000Rfv, "null cannot be cast to non-null type com.ss.android.ugc.aweme.music.uipack.panel.cut.MusicTrimPanelView");
            ((MusicTrimPanelView) interfaceC706000Rfv).hide();
        }
    }

    public final String AV(ChooseMusicDataModel.CurMusicFrom curMusicFrom) {
        int i = C2258991DNe.LIZ[curMusicFrom.ordinal()];
        if (i != 1 && i != 2 && i != 4) {
            if (i != 5) {
                return null;
            }
            return "search_music";
        }
        return "change_music_page";
    }

    @Override // X.InterfaceC2258911DMw
    public final void gl(InterfaceC2258731DMe searchParasitic) {
        Intrinsics.checkNotNullParameter(searchParasitic, "searchParasitic");
        EditText editTextGV = GV();
        ImageView imageView = this.j;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchClearImageView");
            imageView = null;
        }
        searchParasitic.kz(editTextGV, imageView, FV());
    }

    public final String HV(ChooseMusicDataModel.CurMusicFrom curMusicFrom) {
        int i = C2258991DNe.LIZ[curMusicFrom.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 5) {
                        return "";
                    }
                    return "search";
                }
                return "local";
            }
            return "favourite";
        }
        return "list";
    }

    public final boolean WV(MusicBuzModel musicBuzModel) {
        if (!Intrinsics.areEqual(IV().getSelectMusic(), musicBuzModel)) {
            if (IV().getSelectMusic() != null) {
                MusicBuzModel selectMusic = IV().getSelectMusic();
                Intrinsics.checkNotNull(selectMusic);
                if (Intrinsics.areEqual(selectMusic.getMusic().getMid(), musicBuzModel.getMusic().getMid())) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void vV(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        ChooseMusicDataModel chooseMusicDataModelKV = KV();
        chooseMusicDataModelKV.getClass();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new ChooseMusicDataModel$extractMusicResult$1(path, chooseMusicDataModelKV, null), 3, null);
    }

    public final String xV(ChooseMusicDataModel.CurMusicFrom curMusicFrom) {
        int i = C2258991DNe.LIZ[curMusicFrom.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 5) {
                        return null;
                    }
                    return "app_03";
                }
                return "app_04";
            }
            return "app_02";
        }
        return "app_01";
    }

    public final String zV(ChooseMusicDataModel.CurMusicFrom curMusicFrom) {
        int i = C2258991DNe.LIZ[curMusicFrom.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 5) {
                        return null;
                    }
                    return "search_song";
                }
                return "local";
            }
            return "favorite_song";
        }
        return "recommend";
    }

    @Override // X.InterfaceC2258911DMw
    public final boolean LJJLIIIJLLLLLLLZ(MusicBuzModel buzModel) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        ChooseMusicRequest chooseMusicRequestIV = IV();
        if (chooseMusicRequestIV.isImageEditMode()) {
            return chooseMusicRequestIV.isImagesEnableCut();
        }
        if (chooseMusicRequestIV.getCanCut() && !Intrinsics.areEqual(chooseMusicRequestIV.getNotCutMusicId(), buzModel.getMusic().getMid())) {
            if (buzModel.getPresenterDuration() < chooseMusicRequestIV.getCutLimit() && buzModel.getDuration() < chooseMusicRequestIV.getCutLimit()) {
                return chooseMusicRequestIV.getSupportManuallySetMusicLoop();
            }
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2258911DMw
    public final void aU(int i) {
        String str;
        FrameLayout frameLayout = this.f;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentSearch");
            frameLayout = null;
        }
        if (frameLayout.getVisibility() != i) {
            FrameLayout frameLayout3 = this.f;
            if (frameLayout3 != null) {
                frameLayout2 = frameLayout3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("contentSearch");
            }
            frameLayout2.setVisibility(i);
            ViewGroup.LayoutParams layoutParams = EV().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            this.G = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            if (i == 0) {
                SearchMusicIntermediateWrapper searchMusicIntermediateWrapper = this.B;
                if (searchMusicIntermediateWrapper != null && searchMusicIntermediateWrapper.s) {
                    str = "change_music_page";
                } else {
                    str = "search_icon";
                }
                ChooseMusicRequest chooseMusicRequestIV = IV();
                C1234190i74.LIZ.LJFF().LJJJJJ(chooseMusicRequestIV.getCreationId(), chooseMusicRequestIV.getContentType(), chooseMusicRequestIV.getContentSource(), chooseMusicRequestIV.getShootWay(), chooseMusicRequestIV.getEnterFrom(), str);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Serializable serializable;
        MusicPlayerV2 musicPlayerV2;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable(ChooseMusicRequest.class.getName());
        } else {
            serializable = null;
        }
        ChooseMusicRequest chooseMusicRequest = (ChooseMusicRequest) serializable;
        if (chooseMusicRequest == null) {
            ((Activity) context).finish();
            return;
        }
        this.s = chooseMusicRequest;
        if (IV().getHitVolumeFadeOut()) {
            musicPlayerV2 = StaticMusicPlayerV2.LJ;
        } else {
            musicPlayerV2 = new MusicPlayerV2(context, "choose_music");
        }
        this.u = musicPlayerV2;
        Intrinsics.checkNotNull(musicPlayerV2);
        musicPlayerV2.LJIIIIZZ(this);
    }

    @Override // X.C1DQ8
    public final void LJJIJLIJ(float f, int i) {
        this.v = i;
    }

    @Override // X.InterfaceC2258911DMw
    public final void H0(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        OV(buzModel, viewHolder, ChooseMusicDataModel.CurMusicFrom.Search);
    }

    @Override // X.InterfaceC2258911DMw
    public final void V(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        MV(buzModel, viewHolder, ChooseMusicDataModel.CurMusicFrom.Search);
    }

    @Override // X.InterfaceC2258911DMw
    public final void C(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        SV(buzModel, ChooseMusicDataModel.CurMusicFrom.Search, null);
    }

    @Override // X.InterfaceC2258911DMw
    public final void LLLLIILLL(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        NV(buzModel, ChooseMusicDataModel.CurMusicFrom.Search, null);
    }

    @Override // X.C1DQ8
    public final void onFailed(int i, String failedMsg) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(failedMsg, "failedMsg");
        C20306014Qt c20306014Qt = new C20306014Qt();
        c20306014Qt.LIZ.put("failed_code", Integer.valueOf(i));
        c20306014Qt.LIZ.put("failed_msg", failedMsg);
        TerminalMonitor.monitorStatusRate("music_choose_load_music_failed_monitor", 1, c20306014Qt.LIZ());
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttplayer_load_music_fail_choose_music failedCode ");
        sb.append(i);
        sb.append(" failedMsg ");
        sb.append(failedMsg);
        ToolsLogUtil.e(c432510Gqs, StringBuilderCache.release(sb));
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (i == 524289) {
            InterfaceC2259521DPf interfaceC2259521DPfLIZJ = IMusicExternalServiceKt.LIZ().LIZJ();
            String string = applicationContext.getResources().getString(R.string.__res_0x7f1160d3);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            interfaceC2259521DPfLIZJ.LIZ(applicationContext, string);
        } else {
            InterfaceC2259521DPf interfaceC2259521DPfLIZJ2 = IMusicExternalServiceKt.LIZ().LIZJ();
            String string2 = applicationContext.getResources().getString(R.string.__res_0x7f1160d3);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            interfaceC2259521DPfLIZJ2.LIZ(applicationContext, string2);
        }
        XV(this, false, 3);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((LiveData) KV().H.getValue()).observe(this, new C384270EvG(new ALambdaS932S0100000_48(this, 54)));
        ((LiveData) KV().I.getValue()).observe(this, new C384270EvG(new ALambdaS932S0100000_48(this, 55)));
        ((LiveData) KV().f8891J.getValue()).observe(this, new C384270EvG(new ALambdaS932S0100000_48(this, 56)));
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideAVPerformance().step("tool_performance_open_choose_music_panel", "fetch_music_data");
        if (!C2259101DNp.LIZIZ(BV())) {
            KV().Zk1();
        }
        uV();
    }

    @Override // X.InterfaceC2258911DMw
    public final void IA(MusicBuzModel buzModel, C1344750kzO c1344750kzO, String str) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        PV(buzModel, ChooseMusicDataModel.CurMusicFrom.Search, c1344750kzO, str, null);
    }

    @Override // X.InterfaceC2258911DMw
    public final void n0(MusicBuzModel buzModel, int i, int i2) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        ChooseMusicDataModel chooseMusicDataModelKV = KV();
        ChooseMusicDataModel.CurMusicFrom from = ChooseMusicDataModel.CurMusicFrom.Search;
        chooseMusicDataModelKV.getClass();
        Intrinsics.checkNotNullParameter(from, "from");
        chooseMusicDataModelKV.d = buzModel;
        chooseMusicDataModelKV.e = from;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        C2258941DMz.LIZ(i, i2, intent, new ALambdaS984S0100000_48(this, 10));
        C1333640khT.LIZ(i, i2, intent, new ALambdaS984S0100000_48(this, 11));
        SceneContextTracker.pop(zPush);
    }

    public final void NV(MusicBuzModel musicBuzModel, ChooseMusicDataModel.CurMusicFrom curMusicFrom, String str) {
        String activityId;
        String strZV = str;
        if (C2259101DNp.LIZJ(musicBuzModel.getMusic())) {
            C1DNW c1dnwLJFF = C1234190i74.LIZ.LJFF();
            String strAV = AV(curMusicFrom);
            PromotedMusicTagStruct promotedMusicTagStruct = musicBuzModel.getMusic().promotedMusicTag;
            String metaSongIdStr = null;
            if (promotedMusicTagStruct != null) {
                activityId = promotedMusicTagStruct.getActivityId();
            } else {
                activityId = null;
            }
            if (strZV == null) {
                strZV = zV(curMusicFrom);
            }
            String mid = musicBuzModel.getMusic().getMid();
            PromotedMusicTagStruct promotedMusicTagStruct2 = musicBuzModel.getMusic().promotedMusicTag;
            if (promotedMusicTagStruct2 != null) {
                metaSongIdStr = promotedMusicTagStruct2.getMetaSongIdStr();
            }
            c1dnwLJFF.LJJJI(strAV, activityId, strZV, mid, metaSongIdStr);
        }
    }

    public final void SV(MusicBuzModel musicBuzModel, ChooseMusicDataModel.CurMusicFrom curMusicFrom, String str) {
        String activityId;
        String strZV;
        ChooseMusicRequest chooseMusicRequestIV = IV();
        String strAV = AV(curMusicFrom);
        if (!Intrinsics.areEqual(strAV, "search_music")) {
            String strXV = xV(curMusicFrom);
            C1DNW c1dnwLJFF = C1234190i74.LIZ.LJFF();
            String enterFrom = chooseMusicRequestIV.getEnterFrom();
            String mid = musicBuzModel.getMusic().getMid();
            String creationId = chooseMusicRequestIV.getCreationId();
            if (str == null) {
                strZV = zV(curMusicFrom);
            } else {
                strZV = str;
            }
            c1dnwLJFF.LJJIIJ(strAV, enterFrom, mid, creationId, strXV, strZV, chooseMusicRequestIV.getZipUri());
        }
        if (C2259101DNp.LIZJ(musicBuzModel.getMusic())) {
            C1DNW c1dnwLJFF2 = C1234190i74.LIZ.LJFF();
            PromotedMusicTagStruct promotedMusicTagStruct = musicBuzModel.getMusic().promotedMusicTag;
            String metaSongIdStr = null;
            if (promotedMusicTagStruct != null) {
                activityId = promotedMusicTagStruct.getActivityId();
            } else {
                activityId = null;
            }
            String mid2 = musicBuzModel.getMusic().getMid();
            PromotedMusicTagStruct promotedMusicTagStruct2 = musicBuzModel.getMusic().promotedMusicTag;
            if (promotedMusicTagStruct2 != null) {
                metaSongIdStr = promotedMusicTagStruct2.getMetaSongIdStr();
            }
            c1dnwLJFF2.LJIJ(strAV, activityId, str, mid2, metaSongIdStr);
        }
    }

    public final void YV(MusicBuzModel musicBuzModel, From from, Function1<? super String, Unit> function1) {
        String localPath;
        String localPath2 = musicBuzModel.getLocalPath();
        String creationId = IV().getCreationId();
        if (creationId == null || creationId.length() == 0 || (localPath = musicBuzModel.getLocalPath()) == null || localPath.length() == 0 || localPath2 == null || localPath2.length() == 0) {
            function1.invoke(null);
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C0MDN.LIZ, null, new ChooseMusicFragment$tryCopyLocalMusicToDraft$1(function1, localPath2, from, this, null), 2, null);
        }
    }

    public static void XV(ChooseMusicFragment chooseMusicFragment, boolean z, int i) throws Resources.NotFoundException {
        int iLIZ;
        Integer numValueOf;
        MusicPlayerV2 musicPlayerV2;
        if ((i & 1) != 0) {
            z = false;
        }
        if (!chooseMusicFragment.w && (musicPlayerV2 = chooseMusicFragment.u) != null) {
            musicPlayerV2.LJ();
        }
        MusicBuzModel musicBuzModel = chooseMusicFragment.KV().d;
        if (musicBuzModel != null) {
            if (chooseMusicFragment.KV().e != ChooseMusicDataModel.CurMusicFrom.Unknown && chooseMusicFragment.KV().e != ChooseMusicDataModel.CurMusicFrom.Search) {
                String strAV = chooseMusicFragment.AV(chooseMusicFragment.KV().e);
                String strXV = chooseMusicFragment.xV(chooseMusicFragment.KV().e);
                String strZV = chooseMusicFragment.zV(chooseMusicFragment.KV().e);
                C1DNW c1dnwLJFF = C1234190i74.LIZ.LJFF();
                if (z) {
                    MusicPlayerV2 musicPlayerV22 = chooseMusicFragment.u;
                    if (musicPlayerV22 != null) {
                        C1DQ2 c1dq2 = musicPlayerV22.LIZJ;
                        if (c1dq2 != null) {
                            iLIZ = c1dq2.duration();
                        } else {
                            iLIZ = 0;
                        }
                        numValueOf = Integer.valueOf(iLIZ);
                    }
                    numValueOf = null;
                } else {
                    MusicPlayerV2 musicPlayerV23 = chooseMusicFragment.u;
                    if (musicPlayerV23 != null) {
                        iLIZ = musicPlayerV23.LIZ();
                        numValueOf = Integer.valueOf(iLIZ);
                    }
                    numValueOf = null;
                }
                c1dnwLJFF.LJJIIZI(String.valueOf(numValueOf), strAV, chooseMusicFragment.IV().getEnterFrom(), musicBuzModel.getMusic().getMid(), chooseMusicFragment.IV().getCreationId(), strXV, strZV);
            }
            int i2 = C2258991DNe.LIZ[chooseMusicFragment.KV().e.ordinal()];
            if (i2 != 1 && i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        C1DOR c1dorLLLLLJIL = chooseMusicFragment.wV().LLLLLJIL(musicBuzModel);
                        if (c1dorLLLLLJIL != null) {
                            c1dorLLLLLJIL.O(false, false);
                        }
                        chooseMusicFragment.wV().n = null;
                    }
                } else {
                    ImageView imageView = chooseMusicFragment.JV().LJ;
                    if (imageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mIvMusicUseStatus");
                        imageView = null;
                    }
                    imageView.setImageResource(R.drawable.__res_0x7f082948);
                }
            } else {
                ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolderLLLLLILLIL = chooseMusicFragment.wV().LLLLLILLIL(musicBuzModel);
                if (chooseMusicGeneralViewHolderLLLLLILLIL != null) {
                    chooseMusicGeneralViewHolderLLLLLILLIL.O(false, false);
                }
                chooseMusicFragment.wV().n = null;
            }
        }
        ChooseMusicDataModel chooseMusicDataModelKV = chooseMusicFragment.KV();
        ChooseMusicDataModel.CurMusicFrom from = ChooseMusicDataModel.CurMusicFrom.Unknown;
        chooseMusicDataModelKV.getClass();
        Intrinsics.checkNotNullParameter(from, "from");
        chooseMusicDataModelKV.d = null;
        chooseMusicDataModelKV.e = from;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void MV(com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r10, X.C1DOB r11, com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel.CurMusicFrom r12) throws android.content.res.Resources.NotFoundException {
        /*
            r9 = this;
            com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel r0 = r9.KV()
            com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r0 = r0.d
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r10)
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L2e
            com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel r0 = r9.KV()
            com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel$CurMusicFrom r0 = r0.e
            if (r0 != r12) goto L2e
            com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel r2 = r9.KV()
            com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r1 = r2.d
            if (r1 == 0) goto L2a
            com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r0 = r2.f
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L2a
            com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r0 = r2.d
            r2.f = r0
        L2a:
            XV(r9, r3, r4)
        L2d:
            return
        L2e:
            com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel r1 = r9.KV()
            r0 = 0
            r1.f = r0
            com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel r0 = r9.KV()
            com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel$CurMusicFrom r1 = com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel.CurMusicFrom.Unknown
            r0.getClass()
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r0 = 3
            XV(r9, r3, r0)
            com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel r0 = r9.KV()
            r0.getClass()
            java.lang.String r2 = "from"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r2)
            r0.d = r10
            r0.e = r12
            r11.O(r4, r3)
            java.lang.Integer r0 = r10.getCurPlayTime()
            if (r0 == 0) goto L75
            int r0 = r0.intValue()
            if (r0 != 0) goto Lbf
            com.ss.android.ugc.aweme.music.biz.MusicPlayerV2 r1 = r9.u
            if (r1 == 0) goto L75
            int r0 = r10.getPresenterDuration()
            r1.LJI(r10, r3, r0, r3)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L73:
            if (r0 != 0) goto L80
        L75:
            com.ss.android.ugc.aweme.music.biz.MusicPlayerV2 r1 = r9.u
            if (r1 == 0) goto L80
            int r0 = r10.getPresenterDuration()
            r1.LJI(r10, r3, r0, r3)
        L80:
            com.ss.android.ugc.aweme.music.biz.MusicPlayerV2 r0 = r9.u
            if (r0 == 0) goto L8d
            X.1DQ2 r1 = r0.LIZJ
            if (r1 == 0) goto L8d
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.setVolume(r0, r0)
        L8d:
            com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest r1 = r9.IV()
            java.lang.String r3 = r9.AV(r12)
            java.lang.String r0 = "search_music"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L2d
            java.lang.String r7 = r9.xV(r12)
            java.lang.String r8 = r9.zV(r12)
            com.ss.android.ugc.aweme.music.dependencies.IMusicInternalService r0 = X.C1234190i74.LIZ
            X.1DNW r2 = r0.LJFF()
            java.lang.String r4 = r1.getEnterFrom()
            com.ss.android.ugc.aweme.music.model.Music r0 = r10.getMusic()
            java.lang.String r5 = r0.getMid()
            java.lang.String r6 = r1.getCreationId()
            r2.LJJJJIZL(r3, r4, r5, r6, r7, r8)
            return
        Lbf:
            r10.getPresenterDuration()
            com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel r1 = r9.KV()
            com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel$CurMusicFrom r0 = com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel.CurMusicFrom.Search
            r1.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            r1.d = r10
            r1.e = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L73
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicFragment.MV(com.ss.android.ugc.aweme.music.new_model.MusicBuzModel, X.1DOB, com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel$CurMusicFrom):void");
    }

    public final void OV(MusicBuzModel musicBuzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder, final ChooseMusicDataModel.CurMusicFrom curMusicFrom) {
        boolean z;
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        if (!C2259481DPb.LIZ((Activity) context)) {
            return;
        }
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
        if (!C2259481DPb.LIZIZ(musicBuzModel, (Activity) context2)) {
            return;
        }
        if (musicBuzModel.getCollectionType() == MusicBuzModel.CollectionType.COLLECTED) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ChooseMusicRequest chooseMusicRequestIV = IV();
            String strAV = AV(curMusicFrom);
            if (!Intrinsics.areEqual(strAV, "search_music")) {
                C1234190i74.LIZ.LJFF().LJIJJ(strAV, chooseMusicRequestIV.getEnterFrom(), musicBuzModel.getMusic().getMid(), chooseMusicRequestIV.getCreationId(), xV(curMusicFrom), zV(curMusicFrom));
            }
            chooseMusicGeneralViewHolder.q2(true, true);
            C2259481DPb.LIZJ(musicBuzModel, 1, new InterfaceC2259511DPe() { // from class: X.1DNZ
                @Override // X.InterfaceC2259511DPe
                public final void LIZIZ(MusicBuzModel buzModel) throws Resources.NotFoundException {
                    Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                    Context context3 = this.LIZ.getContext();
                    if (context3 != null) {
                        C2259481DPb.LJ(context3, true);
                    }
                    MusicListRepository.d.getValue().c = true;
                }

                @Override // X.InterfaceC2259511DPe
                public final void LIZ(MusicBuzModel buzModel, Throwable throwable) {
                    ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolderLLLLLILLIL;
                    Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    Context context3 = this.LIZ.getContext();
                    boolean z2 = true;
                    if (context3 != null) {
                        C2259481DPb.LIZLLL(context3, true, throwable);
                    }
                    int i = C2259031DNi.LIZ[curMusicFrom.ordinal()];
                    if ((i != 1 && i != 2) || (chooseMusicGeneralViewHolderLLLLLILLIL = this.LIZ.wV().LLLLLILLIL(buzModel)) == null) {
                        return;
                    }
                    if (buzModel.getCollectionType() != MusicBuzModel.CollectionType.COLLECTED) {
                        z2 = false;
                    }
                    chooseMusicGeneralViewHolderLLLLLILLIL.q2(z2, false);
                }
            });
            return;
        }
        ChooseMusicRequest chooseMusicRequestIV2 = IV();
        String strAV2 = AV(curMusicFrom);
        if (!Intrinsics.areEqual(strAV2, "search_music")) {
            C1234190i74.LIZ.LJFF().LJJI(strAV2, chooseMusicRequestIV2.getEnterFrom(), musicBuzModel.getMusic().getMid(), chooseMusicRequestIV2.getCreationId(), xV(curMusicFrom), zV(curMusicFrom));
        }
        chooseMusicGeneralViewHolder.q2(false, true);
        C2259481DPb.LIZJ(musicBuzModel, 0, new InterfaceC2259511DPe() { // from class: X.1DNb
            @Override // X.InterfaceC2259511DPe
            public final void LIZIZ(MusicBuzModel buzModel) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                Context context3 = this.LIZ.getContext();
                if (context3 != null) {
                    C2259481DPb.LJ(context3, false);
                }
            }

            @Override // X.InterfaceC2259511DPe
            public final void LIZ(MusicBuzModel buzModel, Throwable throwable) {
                ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolderLLLLLILLIL;
                Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Context context3 = this.LIZ.getContext();
                if (context3 != null) {
                    C2259481DPb.LIZLLL(context3, false, throwable);
                }
                int i = C2259041DNj.LIZ[curMusicFrom.ordinal()];
                boolean z2 = true;
                if ((i != 1 && i != 2) || (chooseMusicGeneralViewHolderLLLLLILLIL = this.LIZ.wV().LLLLLILLIL(buzModel)) == null) {
                    return;
                }
                if (buzModel.getCollectionType() != MusicBuzModel.CollectionType.COLLECTED) {
                    z2 = false;
                }
                chooseMusicGeneralViewHolderLLLLLILLIL.q2(z2, false);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1277, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wm0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.d = recyclerView;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        RecyclerView recyclerView2 = this.d;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRecyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView3 = this.d;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRecyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setAdapter(wV());
        RecyclerView recyclerView4 = this.d;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRecyclerView");
            recyclerView4 = null;
        }
        recyclerView4.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicFragment$initList$1
            public final int a = UnitUtils.dp2px(12.0d);
            public final int b = UnitUtils.dp2px(4.0d);
            public final int c = UnitUtils.dp2px(8.0d);
            public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(209));

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, int i, RecyclerView parent) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(parent, "parent");
                int itemViewType = this.e.wV().getItemViewType(i);
                if (itemViewType != 256) {
                    if (itemViewType == 512) {
                        outRect.top = ((Number) this.d.getValue()).intValue();
                        outRect.bottom = ((Number) this.d.getValue()).intValue();
                        return;
                    }
                    return;
                }
                outRect.top = this.a;
                outRect.bottom = this.b;
                int i2 = this.c;
                outRect.left = i2;
                outRect.right = i2;
            }
        });
        Scene sceneLIZ = C680410Qfk.LIZ(viewGroup);
        if (isAdded()) {
            this.p = getChildFragmentManager();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dsb);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            ConstraintLayout constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            Intrinsics.checkNotNullParameter(constraintLayout, "<set-?>");
            this.e = constraintLayout;
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3rv_res_0x7f0ac12d);
            if (viewStub != null) {
                viewStub.setLayoutResource(R.layout.__res_0x7f0d201b);
                viewStub.inflate();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ixt);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
            this.f = frameLayout;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._35i_res_0x7f0ac353);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._28k_res_0x7f0abd80);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            EditText editText = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            Intrinsics.checkNotNullParameter(editText, "<set-?>");
            this.h = editText;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jg7);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
            ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
            Intrinsics.checkNotNullParameter(imageView, "<set-?>");
            this.j = imageView;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._28r_res_0x7f0abd87);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
            DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
            Intrinsics.checkNotNullParameter(duxTextView, "<set-?>");
            this.k = duxTextView;
            this.f8895m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pqw);
            this.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.search_btn);
            SearchMusicIntermediateWrapper searchMusicIntermediateWrapper = (SearchMusicIntermediateWrapper) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ixs);
            this.B = searchMusicIntermediateWrapper;
            if (searchMusicIntermediateWrapper != null) {
                FragmentActivity activity = getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                EditText editTextGV = GV();
                ImageView imageView2 = this.j;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSearchClearImageView");
                    imageView2 = null;
                }
                DuxTextView duxTextViewFV = FV();
                C1DNL c1dnl = this.D;
                String creationId = IV().getCreationId();
                if (creationId == null) {
                    creationId = "";
                }
                searchMusicIntermediateWrapper.LIZLLL(activity, sceneLIZ, this, editTextGV, imageView2, duxTextViewFV, false, true, true, c1dnl, new C1DMG("change_music_search_page", creationId, IV().getEnterFrom(), IV().getContentSource(), IV().getContentType(), IV().getShootWay()), true, BV());
            }
            GV().setHint(C817760Vvn.LJ().getString(R.string.__res_0x7f1160ba));
            DmtTextView dmtTextView = this.l;
            if (dmtTextView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS53S0100000_16(this, 40));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GV(), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicFragment$initSearch$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ChooseMusicFragment$initSearch$3.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ChooseMusicFragment$initSearch$3 chooseMusicFragment$initSearch$3, View view) {
                    ChooseMusicFragment chooseMusicFragment = chooseMusicFragment$initSearch$3.a;
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C1281390jLC c1281390jLC = new C1281390jLC("change_music_page", "click", null);
                    ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(chooseMusicFragment$initSearch$3.a, 245);
                    chooseMusicFragment.getClass();
                    OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"com.ss.android.ugc.aweme.search_lite_plugin"}, c1281390jLC);
                    boolean zCheckPluginLoaded = OldPluginService.createIPluginServicebyMonsterPlugin(false).checkPluginLoaded("com.ss.android.ugc.aweme.search_lite_plugin");
                    AsyncService asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
                    if (zCheckPluginLoaded) {
                        chooseMusicFragment.VV();
                        aLambdaS847S0100000_16.invoke();
                    } else {
                        asyncServiceFrom.withDialog(context);
                        asyncServiceFrom.setSnapshot(c1281390jLC);
                        asyncServiceFrom.execute(new ALambdaS485S0200000_12(chooseMusicFragment, (ChooseMusicFragment) aLambdaS847S0100000_16, (Function0<Unit>) 48)).onFailure(AFLambdaS365S0000000_12.get$arr$(171));
                        CrashlyticsWrapper.log("SearchInterceptor", "plugin load with dialog.");
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + chooseMusicFragment$initSearch$3.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cho.fra.ChooseMusicFragment$initSearch$3", "com_ss_android_ugc_aweme_choosemusic_fragment_ChooseMusicFragment$initSearch$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            VV();
        }
        this.A = C545800LLz.LIZIZ(getContext());
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC2258911DMw
    public final void PE(MusicBuzModel buzModel, Integer num, LogPbBean logPbBean, String str) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        TV(buzModel, ChooseMusicDataModel.CurMusicFrom.Search, num, logPbBean, str, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void PV(final com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r23, com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel.CurMusicFrom r24, final X.C1DO3 r25, final java.lang.String r26, java.util.Map<java.lang.String, ? extends java.lang.Object> r27) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicFragment.PV(com.ss.android.ugc.aweme.music.new_model.MusicBuzModel, com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel$CurMusicFrom, X.1DO3, java.lang.String, java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0046 A[PHI: r10
      0x0046: PHI (r10v3 java.lang.String) = (r10v0 java.lang.String), (r10v5 java.lang.String) binds: [B:17:0x0044, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0054 A[PHI: r10
      0x0054: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String), (r10v3 java.lang.String) binds: [B:17:0x0044, B:19:0x004e, B:21:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void TV(com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r24, final com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel.CurMusicFrom r25, java.lang.Integer r26, com.ss.android.ugc.aweme.feed.model.LogPbBean r27, final java.lang.String r28, final java.util.Map<java.lang.String, ? extends java.lang.Object> r29) {
        /*
            r23 = this;
            r4 = r23
            com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest r0 = r4.IV()
            boolean r0 = r0.getHitVolumeFadeOut()
            r1 = 1
            if (r0 == 0) goto Ld0
            com.ss.android.ugc.aweme.music.biz.MusicPlayerV2 r0 = r4.u
            if (r0 == 0) goto L14
            r0.LJIIIZ()
        L14:
            r4.w = r1
        L16:
            com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel r0 = r4.KV()
            r5 = r24
            r0.g = r5
            boolean r0 = r5.getFromLynx()
            r1 = r29
            r2 = r28
            r3 = r25
            if (r0 != 0) goto La7
            com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest r8 = r4.IV()
            r21 = 0
            if (r1 == 0) goto L40
            java.lang.String r0 = "enter_from"
            java.lang.Object r10 = r1.get(r0)
            boolean r0 = r10 instanceof java.lang.String
            if (r0 == 0) goto L40
            java.lang.String r10 = (java.lang.String) r10
            if (r10 != 0) goto L46
        L40:
            java.lang.String r10 = r4.AV(r3)
            if (r1 == 0) goto L54
        L46:
            java.lang.String r0 = "category_id"
            java.lang.Object r14 = r1.get(r0)
            boolean r0 = r14 instanceof java.lang.String
            if (r0 == 0) goto L54
            java.lang.String r14 = (java.lang.String) r14
            if (r14 != 0) goto L58
        L54:
            java.lang.String r14 = r4.xV(r3)
        L58:
            if (r1 == 0) goto L68
            java.lang.String r0 = "category_name"
            java.lang.Object r15 = r1.get(r0)
            boolean r0 = r15 instanceof java.lang.String
            if (r0 == 0) goto L68
            java.lang.String r15 = (java.lang.String) r15
            if (r15 != 0) goto L6c
        L68:
            java.lang.String r15 = r4.zV(r3)
        L6c:
            java.lang.String r6 = r5.getAddType()
            java.lang.String r0 = "video"
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r7 == 0) goto Lba
            java.lang.String r20 = r5.getDocId()
        L7c:
            if (r7 == 0) goto Lcd
            java.lang.String r21 = r5.getListItemId()
        L82:
            com.ss.android.ugc.aweme.music.dependencies.IMusicInternalService r6 = X.C1234190i74.LIZ
            X.1DNW r9 = r6.LJFF()
            java.lang.String r11 = r8.getEnterFrom()
            com.ss.android.ugc.aweme.music.model.Music r6 = r5.getMusic()
            java.lang.String r12 = r6.getMid()
            java.lang.String r13 = r8.getCreationId()
            java.lang.String r19 = r5.getAddType()
            r17 = r27
            r16 = r26
            r22 = r0
            r18 = r2
            r9.LJIILL(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
        La7:
            X.1DQO r8 = r4.o
            android.content.Context r7 = r4.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            X.1DNU r6 = new X.1DNU
            r6.<init>()
            r0 = 1
            r8.LIZIZ(r5, r7, r0, r6)
            return
        Lba:
            if (r2 == 0) goto Lcb
            int r6 = r2.length()
            if (r6 == 0) goto Lcb
            com.ss.android.ugc.aweme.music.model.Music r6 = r5.getMusic()
            java.lang.String r20 = r6.getMid()
            goto L7c
        Lcb:
            r20 = r21
        Lcd:
            r0 = r21
            goto L82
        Ld0:
            com.ss.android.ugc.aweme.music.biz.MusicPlayerV2 r0 = r4.u
            if (r0 == 0) goto L16
            r0.LJ()
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicFragment.TV(com.ss.android.ugc.aweme.music.new_model.MusicBuzModel, com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel$CurMusicFrom, java.lang.Integer, com.ss.android.ugc.aweme.feed.model.LogPbBean, java.lang.String, java.util.Map):void");
    }

    @Override // X.InterfaceC2258911DMw
    public final void fM(String keyword, LogPbBean logPbBean, String enterMethod, String shootType, int i, int i2, String snapShortType, int i3) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(shootType, "shootType");
        Intrinsics.checkNotNullParameter(snapShortType, "snapShortType");
        ChooseMusicRequest chooseMusicRequestIV = IV();
        C1234190i74.LIZ.LJFF().LJIJJLI(chooseMusicRequestIV.getCreationId(), chooseMusicRequestIV.getEnterFrom(), keyword, logPbBean, enterMethod, shootType, i, i2, snapShortType, i3);
    }
}
