package com.ss.android.ugc.aweme.choosemusic.fragment;

import X.C0XNL;
import X.C0ZGF;
import X.C1234190i74;
import X.C1281390jLC;
import X.C1333640khT;
import X.C1344750kzO;
import X.C13488059n;
import X.C1DN9;
import X.C1DNB;
import X.C1DNK;
import X.C1DNM;
import X.C1DNN;
import X.C1DNW;
import X.C1DNX;
import X.C1DO3;
import X.C1DO4;
import X.C1DQ2;
import X.C1DQ8;
import X.C1DQO;
import X.C1DQS;
import X.C1DQW;
import X.C2258941DMz;
import X.C2259481DPb;
import X.InterfaceC2250071CvK;
import X.InterfaceC2258711DMc;
import X.InterfaceC2258731DMe;
import X.InterfaceC2258911DMw;
import X.InterfaceC2259511DPe;
import X.InterfaceC706000Rfv;
import Y.ACListenerS552S0100000_28;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.choosemusic.fragment.LyricChooseMusicDataModel;
import com.ss.android.ugc.aweme.choosemusic.fragment.LyricChooseMusicFragment;
import com.ss.android.ugc.aweme.choosemusic.view.SearchMusicIntermediateWrapper;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.biz.MusicPlayerV2;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicLyricRequest;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;
import com.ss.android.ugc.aweme.music.model.CutMusicParams;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.music.uipack.adapter.ChooseMusicRapidAdapter;
import com.ss.android.ugc.aweme.music.uipack.adapter.viewholder.ChooseMusicGeneralViewHolder;
import com.ss.android.ugc.aweme.music.uipack.panel.cut.MusicTrimPanelView;
import com.ss.android.ugc.aweme.mute.api.IVoiceSceneService;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.music.SearchChooseMusicExtraInfo;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS105S1300000_48;
import kotlin.jvm.internal.ALambdaS321S0300000_48;
import kotlin.jvm.internal.ALambdaS368S0300000_48;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class LyricChooseMusicFragment extends Fragment implements InterfaceC2258911DMw, SceneInterface {
    public static final /* synthetic */ int E = 0;
    public final C1DNN A;
    public int B;
    public final Lazy C;
    public final Lazy D;
    public View d;
    public RecyclerView e;
    public FrameLayout f;
    public View g;
    public EditText h;
    public ImageView j;
    public DuxTextView k;
    public DoubleBallLoadingDialog l;
    public ChooseMusicLyricRequest o;
    public MusicPlayerV2 q;
    public final ChooseMusicGeneralViewHolder.StyleConfig r;
    public C1DO4 s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f8898t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public SearchMusicIntermediateWrapper x;
    public final C1DNB y;
    public C1DNK z;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 157));

    /* renamed from: m, reason: collision with root package name */
    public final C1DQO f8897m = new C1DQO();
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(65));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 61));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/choosemusic/fragment/LyricChooseMusicFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LyricChooseMusicFragment";
    }

    @Override // X.InterfaceC2258911DMw
    public final void qU() throws Resources.NotFoundException {
        SV(false);
    }

    public final ValueAnimator AV() {
        Object value = this.C.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ValueAnimator) value;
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

    public final EditText FV() {
        EditText editText = this.h;
        if (editText != null) {
            return editText;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mSearchEditView");
        return null;
    }

    public final ValueAnimator GV() {
        Object value = this.D.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ValueAnimator) value;
    }

    public final ChooseMusicLyricRequest HV() {
        ChooseMusicLyricRequest chooseMusicLyricRequest = this.o;
        if (chooseMusicLyricRequest != null) {
            return chooseMusicLyricRequest;
        }
        Intrinsics.throwUninitializedPropertyAccessException("request");
        return null;
    }

    public final View IV() {
        View view = this.d;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tipView");
        return null;
    }

    public final LyricChooseMusicDataModel JV() {
        return (LyricChooseMusicDataModel) this.p.getValue();
    }

    public final ChooseMusicRapidAdapter uV() {
        return (ChooseMusicRapidAdapter) this.w.getValue();
    }

    public final RecyclerView xV() {
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentRecyclerView");
        return null;
    }

    public final FrameLayout zV() {
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentSearch");
        return null;
    }

    public final boolean TV() {
        if (((Boolean) this.u.getValue()).booleanValue() && ((Boolean) this.v.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        MusicPlayerV2 musicPlayerV2 = this.q;
        if (musicPlayerV2 != null) {
            musicPlayerV2.LJII();
        }
        if (TV()) {
            ((IVoiceSceneService) this.f8898t.getValue()).LIZIZ(this.s);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, Resources.NotFoundException, SecurityException {
        super.onPause();
        EditText editTextFV = FV();
        if (editTextFV != null) {
            editTextFV.clearFocus();
        }
        EditText editTextFV2 = FV();
        if (editTextFV2 != null) {
            editTextFV2.setFocusable(true);
        }
        EditText editTextFV3 = FV();
        if (editTextFV3 != null) {
            editTextFV3.setFocusableInTouchMode(false);
        }
        SV(false);
    }

    public final void RV() {
        C1DNK c1dnkS;
        Fragment fragment;
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        if (childFragmentManager.findFragmentById(R.id.ixt) == null) {
            ChooseMusicGeneralViewHolder.StyleConfig styleConfig = new ChooseMusicGeneralViewHolder.StyleConfig();
            styleConfig.setDisableNoLyric(true);
            styleConfig.or(this.r);
            SearchChooseMusicExtraInfo searchChooseMusicExtraInfoLIZ = C1DNX.LIZ(styleConfig, null, HV());
            ISearchService iSearchService = (ISearchService) ServiceManagerExt.getOrNull(ISearchService.class);
            if (iSearchService != null) {
                c1dnkS = iSearchService.S(searchChooseMusicExtraInfoLIZ);
            } else {
                c1dnkS = null;
            }
            this.z = c1dnkS;
            if (c1dnkS != null && (fragment = c1dnkS.getFragment()) != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                fragmentTransactionBeginTransaction.add(R.id.ixt, fragment);
                fragmentTransactionBeginTransaction.addToBackStack(null);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
            C1DNK c1dnk = this.z;
            if (c1dnk != null) {
                c1dnk.tL(this.A);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [X.1DNB] */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.1DNN] */
    public LyricChooseMusicFragment() {
        ChooseMusicGeneralViewHolder.StyleConfig styleConfig = new ChooseMusicGeneralViewHolder.StyleConfig();
        styleConfig.setHasCut(true);
        styleConfig.setDarkModel(true);
        this.r = styleConfig;
        this.f8898t = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(66));
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(64));
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(179));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 57));
        this.y = new InterfaceC2258711DMc() { // from class: X.1DNB
            @Override // X.InterfaceC2258711DMc
            public final void onExit() {
            }

            @Override // X.InterfaceC2258711DMc
            public final void tz() {
            }

            @Override // X.InterfaceC2258711DMc
            public final void yJ() {
            }

            @Override // X.InterfaceC2258711DMc
            public final void onClear() {
                this.a.zV().setVisibility(8);
                C1DNK c1dnk = this.a.z;
                if (c1dnk != null) {
                    c1dnk.onHide();
                }
            }

            @Override // X.InterfaceC2258711DMc
            public final void onCancel() {
                int i = 0;
                this.a.xV().setVisibility(0);
                this.a.CV().setVisibility(0);
                this.a.zV().setVisibility(8);
                View viewIV = this.a.IV();
                if (!this.a.HV().getShowTip()) {
                    i = 8;
                }
                viewIV.setVisibility(i);
                LyricChooseMusicFragment lyricChooseMusicFragment = this.a;
                ViewGroup.LayoutParams layoutParams = lyricChooseMusicFragment.EV().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                lyricChooseMusicFragment.B = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                this.a.GV().cancel();
                this.a.AV().cancel();
                this.a.GV().start();
                C1DNK c1dnk = this.a.z;
                if (c1dnk != null) {
                    c1dnk.onHide();
                }
            }

            @Override // X.InterfaceC2258711DMc
            public final void DR() {
                SearchMusicIntermediateWrapper searchMusicIntermediateWrapper = this.a.x;
                if (searchMusicIntermediateWrapper != null && searchMusicIntermediateWrapper.getVisibility() == 8) {
                    if (this.a.xV().getVisibility() == 0) {
                        this.a.xV().setVisibility(8);
                        this.a.CV().setVisibility(8);
                        this.a.IV().setVisibility(8);
                        LyricChooseMusicFragment lyricChooseMusicFragment = this.a;
                        ViewGroup.LayoutParams layoutParams = lyricChooseMusicFragment.EV().getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                        lyricChooseMusicFragment.B = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                        this.a.GV().cancel();
                        this.a.AV().cancel();
                        this.a.AV().start();
                        C1234190i74.LIZ.LJFF().LJJIZ(this.a.HV().getCreationId());
                    }
                    this.a.zV().setVisibility(8);
                    C1DNK c1dnk = this.a.z;
                    if (c1dnk != null) {
                        c1dnk.onHide();
                    }
                }
            }

            @Override // X.InterfaceC2258711DMc
            public final void D5(String text, String searchType) {
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(searchType, "searchType");
                this.a.xV().setVisibility(8);
                this.a.zV().setVisibility(0);
                C1DNK c1dnk = this.a.z;
                if (c1dnk != null) {
                    c1dnk.fL(text, searchType, "lyricsticker_song_search", null, null);
                }
            }
        };
        this.A = new C0ZGF() { // from class: X.1DNN
            @Override // X.C0ZGF
            public final void LIZ(MusicModel model, final C1DO7 callback, String str, Map<String, Object> musicExtraParams) throws Resources.NotFoundException {
                JSONObject jSONObject;
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(musicExtraParams, "musicExtraParams");
                LyricChooseMusicFragment lyricChooseMusicFragment = this.LIZ;
                Object obj = ((LinkedHashMap) musicExtraParams).get("logExtra");
                if (obj instanceof JSONObject) {
                    jSONObject = (JSONObject) obj;
                } else {
                    jSONObject = null;
                }
                lyricChooseMusicFragment.NV(C1344740kzN.LJ(model, null, jSONObject), LyricChooseMusicDataModel.CurMusicFrom.Search, new C1DO3() { // from class: X.1DNO
                    @Override // X.C1DO3
                    public final void onCancel() {
                        callback.onCancel();
                    }

                    @Override // X.C1DO3
                    public final void LIZ(int i, boolean z) {
                        callback.LIZ();
                    }
                });
            }

            @Override // X.C0ZGF
            public final void LIZIZ(MusicModel musicModel, String str, int i, LogPbBean logPbBean, String str2, Map<String, Object> musicExtraParams) {
                JSONObject jSONObject;
                Intrinsics.checkNotNullParameter(musicModel, "musicModel");
                Intrinsics.checkNotNullParameter(musicExtraParams, "musicExtraParams");
                LyricChooseMusicFragment lyricChooseMusicFragment = this.LIZ;
                Object obj = ((LinkedHashMap) musicExtraParams).get("log_extra");
                if (obj instanceof JSONObject) {
                    jSONObject = (JSONObject) obj;
                } else {
                    jSONObject = null;
                }
                lyricChooseMusicFragment.PV(C1344740kzN.LJ(musicModel, str, jSONObject), LyricChooseMusicDataModel.CurMusicFrom.Search, Integer.valueOf(i), logPbBean, str2);
            }
        };
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 59));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 60));
    }

    public static String BV(LyricChooseMusicDataModel.CurMusicFrom curMusicFrom) {
        int i = C1DN9.LIZ[curMusicFrom.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return "search_music";
        }
        return "change_music_page";
    }

    public static String vV(LyricChooseMusicDataModel.CurMusicFrom curMusicFrom) {
        int i = C1DN9.LIZ[curMusicFrom.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return "app_03";
        }
        return "app_01";
    }

    public static String wV(LyricChooseMusicDataModel.CurMusicFrom curMusicFrom) {
        int i = C1DN9.LIZ[curMusicFrom.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return "search_song";
        }
        return "recommend";
    }

    @Override // X.InterfaceC2258911DMw
    public final boolean LJJLIIIJLLLLLLLZ(MusicBuzModel buzModel) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        ChooseMusicLyricRequest chooseMusicLyricRequestHV = HV();
        if (buzModel.getPresenterDuration() < chooseMusicLyricRequestHV.getCutLimit() && buzModel.getDuration() < chooseMusicLyricRequestHV.getCutLimit()) {
            return chooseMusicLyricRequestHV.getSupportManuallySetMusicLoop();
        }
        return true;
    }

    @Override // X.InterfaceC2258911DMw
    public final void gl(InterfaceC2258731DMe searchParasitic) {
        Intrinsics.checkNotNullParameter(searchParasitic, "searchParasitic");
        EditText editTextFV = FV();
        ImageView imageView = this.j;
        DuxTextView duxTextView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchClearImageView");
            imageView = null;
        }
        DuxTextView duxTextView2 = this.k;
        if (duxTextView2 != null) {
            duxTextView = duxTextView2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchCancel");
        }
        searchParasitic.kz(editTextFV, imageView, duxTextView);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(final Context context) {
        Serializable serializable;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable(ChooseMusicLyricRequest.class.getName());
        } else {
            serializable = null;
        }
        ChooseMusicLyricRequest chooseMusicLyricRequest = (ChooseMusicLyricRequest) serializable;
        if (chooseMusicLyricRequest == null) {
            ((Activity) context).finish();
            return;
        }
        this.o = chooseMusicLyricRequest;
        MusicPlayerV2 musicPlayerV2 = new MusicPlayerV2(context, "lyric_choose_music");
        this.q = musicPlayerV2;
        Intrinsics.checkNotNull(musicPlayerV2);
        musicPlayerV2.LJIIIIZZ(new C1DQ8() { // from class: X.1DN4
            @Override // X.C1DQ8
            public final void LJJIFFI() {
            }

            @Override // X.C1DQ8
            public final void LJJII() {
            }

            @Override // X.C1DQ8
            public final void LJJIJLIJ(float f, int i) {
            }

            @Override // X.C1DQ8
            public final void LJL() {
            }

            @Override // X.C1DQ8
            public final void onPrepared() {
            }

            @Override // X.C1DQ8
            public final void onPlayCompleted() throws Resources.NotFoundException {
                this.a.SV(true);
            }

            @Override // X.C1DQ8
            public final void LJ() throws Resources.NotFoundException {
                MusicBuzModel musicBuzModel = this.a.JV().b;
                if (musicBuzModel != null) {
                    LyricChooseMusicFragment lyricChooseMusicFragment = this.a;
                    if (C1DN5.LIZ[lyricChooseMusicFragment.JV().c.ordinal()] == 1) {
                        ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolderLLLLLILLIL = lyricChooseMusicFragment.uV().LLLLLILLIL(musicBuzModel);
                        if (chooseMusicGeneralViewHolderLLLLLILLIL != null) {
                            chooseMusicGeneralViewHolderLLLLLILLIL.O(false, true);
                        }
                        lyricChooseMusicFragment.uV().n = musicBuzModel;
                    }
                }
            }

            @Override // X.C1DQ8
            public final void onFailed(int i, String failedMsg) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(failedMsg, "failedMsg");
                if (i == 524289) {
                    InterfaceC2259521DPf interfaceC2259521DPfLIZJ = IMusicExternalServiceKt.LIZ().LIZJ();
                    Context context2 = context;
                    String string = this.a.getResources().getString(R.string.__res_0x7f1160d3);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    interfaceC2259521DPfLIZJ.LIZ(context2, string);
                } else {
                    InterfaceC2259521DPf interfaceC2259521DPfLIZJ2 = IMusicExternalServiceKt.LIZ().LIZJ();
                    Context context3 = context;
                    String string2 = this.a.getResources().getString(R.string.__res_0x7f1160d3);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    interfaceC2259521DPfLIZJ2.LIZ(context3, string2);
                }
                this.a.SV(false);
            }
        });
    }

    public final void SV(boolean z) throws Resources.NotFoundException {
        int iLIZ;
        Integer numValueOf;
        MusicPlayerV2 musicPlayerV2 = this.q;
        if (musicPlayerV2 != null) {
            musicPlayerV2.LJ();
        }
        MusicBuzModel musicBuzModel = JV().b;
        if (musicBuzModel != null) {
            if (JV().c == LyricChooseMusicDataModel.CurMusicFrom.Recommend) {
                String strBV = BV(JV().c);
                String strVV = vV(JV().c);
                String strWV = wV(JV().c);
                C1DNW c1dnwLJFF = C1234190i74.LIZ.LJFF();
                if (z) {
                    MusicPlayerV2 musicPlayerV22 = this.q;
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
                    MusicPlayerV2 musicPlayerV23 = this.q;
                    if (musicPlayerV23 != null) {
                        iLIZ = musicPlayerV23.LIZ();
                        numValueOf = Integer.valueOf(iLIZ);
                    }
                    numValueOf = null;
                }
                c1dnwLJFF.LJJIIZI(String.valueOf(numValueOf), strBV, HV().getEnterFrom(), musicBuzModel.getMusic().getMid(), HV().getCreationId(), strVV, strWV);
            }
            if (C1DN9.LIZ[JV().c.ordinal()] == 1) {
                ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolderLLLLLILLIL = uV().LLLLLILLIL(musicBuzModel);
                if (chooseMusicGeneralViewHolderLLLLLILLIL != null) {
                    chooseMusicGeneralViewHolderLLLLLILLIL.O(false, false);
                }
                uV().n = null;
            }
        }
        LyricChooseMusicDataModel lyricChooseMusicDataModelJV = JV();
        LyricChooseMusicDataModel.CurMusicFrom from = LyricChooseMusicDataModel.CurMusicFrom.Unknown;
        lyricChooseMusicDataModelJV.getClass();
        Intrinsics.checkNotNullParameter(from, "from");
        lyricChooseMusicDataModelJV.b = null;
        lyricChooseMusicDataModelJV.c = from;
    }

    @Override // X.InterfaceC2258911DMw
    public final void aU(int i) {
        if (zV().getVisibility() != i) {
            zV().setVisibility(i);
            if (i == 0) {
                xV().setVisibility(8);
                CV().setVisibility(8);
                if (HV().getShowTip()) {
                    IV().setVisibility(8);
                }
            } else {
                xV().setVisibility(0);
                CV().setVisibility(0);
                if (HV().getShowTip()) {
                    IV().setVisibility(0);
                }
            }
            ViewGroup.LayoutParams layoutParams = EV().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            this.B = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            if (i == 0) {
                GV().cancel();
                AV().cancel();
                AV().start();
                C1234190i74.LIZ.LJFF().LJJIZ(HV().getCreationId());
                return;
            }
            GV().cancel();
            AV().cancel();
            GV().start();
        }
    }

    @Override // X.InterfaceC2258911DMw
    public final void C(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        OV(buzModel, LyricChooseMusicDataModel.CurMusicFrom.Search);
    }

    @Override // X.InterfaceC2258911DMw
    public final void H0(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        MV(buzModel, viewHolder, LyricChooseMusicDataModel.CurMusicFrom.Search);
    }

    @Override // X.InterfaceC2258911DMw
    public final void LLLLIILLL(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
    }

    @Override // X.InterfaceC2258911DMw
    public final void V(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        KV(buzModel, viewHolder, LyricChooseMusicDataModel.CurMusicFrom.Search);
    }

    public final void OV(MusicBuzModel musicBuzModel, LyricChooseMusicDataModel.CurMusicFrom curMusicFrom) {
        ChooseMusicLyricRequest chooseMusicLyricRequestHV = HV();
        String strBV = BV(curMusicFrom);
        if (!Intrinsics.areEqual(strBV, "search_music")) {
            C1234190i74.LIZ.LJFF().LJJIIJ(strBV, chooseMusicLyricRequestHV.getEnterFrom(), musicBuzModel.getMusic().getMid(), chooseMusicLyricRequestHV.getCreationId(), vV(curMusicFrom), wV(curMusicFrom), chooseMusicLyricRequestHV.getZipUri());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideAVPerformance().step("tool_performance_open_choose_music_panel", "fetch_music_data_lyric");
        JV().Yk1();
    }

    public final void UV(Function0<Unit> function0, Function0<Unit> function02) {
        C1DNM c1dnmLIZLLL = IMusicExternalServiceKt.LIZ().LIZLLL(IMusicExternalService.SPKey.ChooseMusic);
        if (c1dnmLIZLLL != null && c1dnmLIZLLL.get("key_choose_music_lyric_use_dialog_first_click", true) && c1dnmLIZLLL.get("key_choose_music_lyric_use_dialog_count") < 3) {
            View view = getView();
            Intrinsics.checkNotNull(view);
            DmtDialog.Builder builder = new DmtDialog.Builder(view.getContext());
            builder.setMessage(R.string.__res_0x7f1120ce);
            builder.setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS552S0100000_28(function02, 1));
            builder.setPositiveButton(R.string.__res_0x7f11b5b2, new ACListenerS552S0100000_28(function0, 2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(builder.create().showDefaultDialog());
            c1dnmLIZLLL.LIZIZ("key_choose_music_lyric_use_dialog_first_click", false);
            int i = c1dnmLIZLLL.get("key_choose_music_lyric_use_dialog_count");
            if (i < 3) {
                c1dnmLIZLLL.LIZJ("key_choose_music_lyric_use_dialog_count", i + 1);
                return;
            }
            return;
        }
        function0.invoke();
    }

    @Override // X.InterfaceC2258911DMw
    public final void IA(MusicBuzModel buzModel, C1344750kzO c1344750kzO, String str) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        NV(buzModel, LyricChooseMusicDataModel.CurMusicFrom.Search, c1344750kzO);
    }

    @Override // X.InterfaceC2258911DMw
    public final void n0(MusicBuzModel buzModel, int i, int i2) {
        C1DQ2 c1dq2;
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        MusicPlayerV2 musicPlayerV2 = this.q;
        if (musicPlayerV2 != null && (c1dq2 = musicPlayerV2.LIZJ) != null) {
            c1dq2.LJ(i, i2, false, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        C2258941DMz.LIZ(i, i2, intent, new ALambdaS984S0100000_48(this, 12));
        C1333640khT.LIZ(i, i2, intent, new ALambdaS984S0100000_48(this, 13));
        SceneContextTracker.pop(zPush);
    }

    public final void KV(MusicBuzModel musicBuzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder, LyricChooseMusicDataModel.CurMusicFrom from) throws Resources.NotFoundException {
        if (TextUtils.isEmpty(musicBuzModel.getMusic().getLrcUrl())) {
            return;
        }
        if (Intrinsics.areEqual(JV().b, musicBuzModel) && JV().c == from) {
            SV(false);
            return;
        }
        SV(false);
        LyricChooseMusicDataModel lyricChooseMusicDataModelJV = JV();
        lyricChooseMusicDataModelJV.getClass();
        Intrinsics.checkNotNullParameter(from, "from");
        lyricChooseMusicDataModelJV.b = musicBuzModel;
        lyricChooseMusicDataModelJV.c = from;
        chooseMusicGeneralViewHolder.O(true, false);
        MusicPlayerV2 musicPlayerV2 = this.q;
        if (musicPlayerV2 != null) {
            musicPlayerV2.LJFF(musicBuzModel);
        }
        ChooseMusicLyricRequest chooseMusicLyricRequestHV = HV();
        String strBV = BV(from);
        if (Intrinsics.areEqual(strBV, "search_music")) {
            return;
        }
        C1234190i74.LIZ.LJFF().LJJJJIZL(strBV, chooseMusicLyricRequestHV.getEnterFrom(), musicBuzModel.getMusic().getMid(), chooseMusicLyricRequestHV.getCreationId(), vV(from), wV(from));
    }

    public final void MV(MusicBuzModel musicBuzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder, final LyricChooseMusicDataModel.CurMusicFrom curMusicFrom) {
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
            ChooseMusicLyricRequest chooseMusicLyricRequestHV = HV();
            String strBV = BV(curMusicFrom);
            if (!Intrinsics.areEqual(strBV, "search_music")) {
                C1234190i74.LIZ.LJFF().LJIJJ(strBV, chooseMusicLyricRequestHV.getEnterFrom(), musicBuzModel.getMusic().getMid(), chooseMusicLyricRequestHV.getCreationId(), vV(curMusicFrom), wV(curMusicFrom));
            }
            chooseMusicGeneralViewHolder.q2(true, true);
            C2259481DPb.LIZJ(musicBuzModel, 1, new InterfaceC2259511DPe() { // from class: X.1DNC
                @Override // X.InterfaceC2259511DPe
                public final void LIZIZ(MusicBuzModel buzModel) throws Resources.NotFoundException {
                    Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                    Context context3 = this.LIZ.getContext();
                    if (context3 != null) {
                        C2259481DPb.LJ(context3, true);
                    }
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
                    if (C1DN7.LIZ[curMusicFrom.ordinal()] == 1 && (chooseMusicGeneralViewHolderLLLLLILLIL = this.LIZ.uV().LLLLLILLIL(buzModel)) != null) {
                        if (buzModel.getCollectionType() != MusicBuzModel.CollectionType.COLLECTED) {
                            z2 = false;
                        }
                        chooseMusicGeneralViewHolderLLLLLILLIL.q2(z2, false);
                    }
                }
            });
            return;
        }
        ChooseMusicLyricRequest chooseMusicLyricRequestHV2 = HV();
        String strBV2 = BV(curMusicFrom);
        if (!Intrinsics.areEqual(strBV2, "search_music")) {
            C1234190i74.LIZ.LJFF().LJJI(strBV2, chooseMusicLyricRequestHV2.getEnterFrom(), musicBuzModel.getMusic().getMid(), chooseMusicLyricRequestHV2.getCreationId(), vV(curMusicFrom), wV(curMusicFrom));
        }
        chooseMusicGeneralViewHolder.q2(false, true);
        C2259481DPb.LIZJ(musicBuzModel, 0, new InterfaceC2259511DPe() { // from class: X.1DND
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
                boolean z2 = true;
                if (C1DN8.LIZ[curMusicFrom.ordinal()] == 1 && (chooseMusicGeneralViewHolderLLLLLILLIL = this.LIZ.uV().LLLLLILLIL(buzModel)) != null) {
                    if (buzModel.getCollectionType() != MusicBuzModel.CollectionType.COLLECTED) {
                        z2 = false;
                    }
                    chooseMusicGeneralViewHolderLLLLLILLIL.q2(z2, false);
                }
            }
        });
    }

    public final void NV(final MusicBuzModel musicBuzModel, final LyricChooseMusicDataModel.CurMusicFrom curMusicFrom, final C1DO3 c1do3) throws Resources.NotFoundException {
        boolean zIsAutoLoop;
        int selectMusicStart = 0;
        SV(false);
        ChooseMusicLyricRequest chooseMusicLyricRequestHV = HV();
        boolean zAreEqual = Intrinsics.areEqual(chooseMusicLyricRequestHV.getContentType(), "multi_photo");
        String mid = musicBuzModel.getMusic().getMid();
        if (mid == null) {
            mid = "";
        }
        C1234190i74.LIZ.LJFF().LJJIJIL(mid, chooseMusicLyricRequestHV.getCreationId(), chooseMusicLyricRequestHV.getShootWay(), chooseMusicLyricRequestHV.getContentType(), chooseMusicLyricRequestHV.getContentSource(), chooseMusicLyricRequestHV.getEnterFrom(), null, null, null, zAreEqual);
        if (this.n.getValue() instanceof MusicTrimPanelView) {
            InterfaceC706000Rfv interfaceC706000Rfv = (InterfaceC706000Rfv) this.n.getValue();
            Intrinsics.checkNotNull(interfaceC706000Rfv, "null cannot be cast to non-null type com.ss.android.ugc.aweme.music.uipack.panel.cut.MusicTrimPanelView");
            MusicTrimPanelView musicTrimPanelView = (MusicTrimPanelView) interfaceC706000Rfv;
            View viewRequireView = requireView();
            Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            int cutLimit = HV().getCutLimit();
            if (Intrinsics.areEqual(HV().getSelectMusic(), musicBuzModel)) {
                selectMusicStart = HV().getSelectMusicStart();
            }
            if (Intrinsics.areEqual(HV().getSelectMusic(), musicBuzModel)) {
                zIsAutoLoop = HV().isLoopSwitchOn();
            } else {
                zIsAutoLoop = HV().isAutoLoop();
            }
            musicTrimPanelView.LJIIIZ(musicBuzModel, viewRequireView, fragmentActivityRequireActivity, cutLimit, new CutMusicParams(selectMusicStart, zIsAutoLoop, HV().getSupportManuallySetMusicLoop(), false, false, 0, 120), new ALambdaS368S0300000_48(c1do3, musicBuzModel, this, 2), new Function7<Integer, Integer, Boolean, Boolean, Boolean, Long, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.choosemusic.fragment.LyricChooseMusicFragment$handleCut$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(7);
                }

                @Override // kotlin.jvm.functions.Function7
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Boolean bool, Boolean bool2, Boolean bool3, Long l, Boolean bool4) {
                    C1DQS c1dqsLJIIJ;
                    Object obj;
                    final int iIntValue = num.intValue();
                    final int iIntValue2 = num2.intValue();
                    final boolean zBooleanValue = bool.booleanValue();
                    bool2.booleanValue();
                    boolean zBooleanValue2 = bool3.booleanValue();
                    long jLongValue = l.longValue();
                    boolean zBooleanValue3 = bool4.booleanValue();
                    C1DO3 c1do32 = c1do3;
                    if (c1do32 != null) {
                        c1do32.LIZ(iIntValue, zBooleanValue);
                    }
                    final LyricChooseMusicFragment lyricChooseMusicFragment = this;
                    final MusicBuzModel musicBuzModel2 = musicBuzModel;
                    final LyricChooseMusicDataModel.CurMusicFrom curMusicFrom2 = curMusicFrom;
                    lyricChooseMusicFragment.UV(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.choosemusic.fragment.LyricChooseMusicFragment$handleCut$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            String str;
                            LyricChooseMusicDataModel lyricChooseMusicDataModelJV = lyricChooseMusicFragment.JV();
                            MusicBuzModel musicBuzModel3 = musicBuzModel2;
                            int i = iIntValue;
                            boolean z = zBooleanValue;
                            LyricChooseMusicFragment lyricChooseMusicFragment2 = lyricChooseMusicFragment;
                            LyricChooseMusicDataModel.CurMusicFrom curMusicFrom3 = curMusicFrom2;
                            lyricChooseMusicFragment2.getClass();
                            int i2 = C1DN9.LIZ[curMusicFrom3.ordinal()];
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    str = "";
                                } else {
                                    str = "search";
                                }
                            } else {
                                str = "list";
                            }
                            lyricChooseMusicDataModelJV.al1(musicBuzModel3, i, z, str, null);
                            FragmentActivity activity = lyricChooseMusicFragment.getActivity();
                            if (activity != null) {
                                activity.finish();
                            }
                            return Unit.INSTANCE;
                        }
                    }, new ALambdaS879S0100000_48(this, 58));
                    IMusicExternalService iMusicExternalService = (IMusicExternalService) ServiceManagerExt.getOrNull(IMusicExternalService.class);
                    if (iMusicExternalService != null && (c1dqsLJIIJ = iMusicExternalService.LJIIJ()) != null) {
                        HashMap map = new HashMap();
                        MusicBuzModel musicBuzModel3 = musicBuzModel;
                        LyricChooseMusicFragment lyricChooseMusicFragment2 = this;
                        map.put("enter_from", "video_shoot_page");
                        map.put("music_id", String.valueOf(musicBuzModel3.getMusic().getMid()));
                        map.put("creation_id", String.valueOf(lyricChooseMusicFragment2.HV().getCreationId()));
                        map.put("music_edit_duration", String.valueOf(jLongValue));
                        String str = ProfileManager.VERSION;
                        if (!zBooleanValue2) {
                            obj = "0";
                        } else {
                            obj = ProfileManager.VERSION;
                        }
                        map.put("is_edit", obj);
                        map.put("shoot_way", String.valueOf(lyricChooseMusicFragment2.HV().getShootWay()));
                        map.put("content_type", String.valueOf(lyricChooseMusicFragment2.HV().getContentType()));
                        map.put("content_source", String.valueOf(lyricChooseMusicFragment2.HV().getContentSource()));
                        if (!zBooleanValue3) {
                            str = "0";
                        }
                        map.put("is_click_blank_space", str);
                        c1dqsLJIIJ.onEventV3("save_music_clip", map);
                    }
                    return Unit.INSTANCE;
                }
            }, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v45, types: [X.1DO4] */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1278, viewGroup, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q___res_0x7f0a72ac).setBackgroundResource(R.drawable.__res_0x7f080c5a);
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ng_)).setImageResource(R.drawable.__res_0x7f08308f);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._28k_res_0x7f0abd80);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
        textView.setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57ffffff"));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jg7);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        imageView.setImageResource(R.drawable.__res_0x7f08308c);
        ViewCompat.setAccessibilityDelegate(imageView, new C13488059n());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._28r_res_0x7f0abd87);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qbk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewIV = IV();
        if (HV().getShowTip()) {
            i = 0;
        } else {
            i = 8;
        }
        viewIV.setVisibility(i);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wm0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.e = recyclerView;
        xV().setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        xV().setAdapter(uV());
        xV().addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.ss.android.ugc.aweme.choosemusic.fragment.LyricChooseMusicFragment$initList$1
            public final int a = UnitUtils.dp2px(12.0d);
            public final int b = UnitUtils.dp2px(4.0d);
            public final int c = UnitUtils.dp2px(8.0d);
            public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(211));

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, int i3, RecyclerView parent) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(parent, "parent");
                int itemViewType = this.e.uV().getItemViewType(i3);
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
                int i4 = this.c;
                outRect.left = i4;
                outRect.right = i4;
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ixt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.f = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._35i_res_0x7f0ac353);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._28k_res_0x7f0abd80);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        EditText editText = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        Intrinsics.checkNotNullParameter(editText, "<set-?>");
        this.h = editText;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jg7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        Intrinsics.checkNotNullParameter(imageView2, "<set-?>");
        this.j = imageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._28r_res_0x7f0abd87);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        Intrinsics.checkNotNullParameter(duxTextView, "<set-?>");
        this.k = duxTextView;
        SearchMusicIntermediateWrapper searchMusicIntermediateWrapper = (SearchMusicIntermediateWrapper) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ixs);
        this.x = searchMusicIntermediateWrapper;
        if (searchMusicIntermediateWrapper != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            EditText editTextFV = FV();
            ImageView imageView3 = this.j;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSearchClearImageView");
                imageView3 = null;
            }
            DuxTextView duxTextView2 = this.k;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSearchCancel");
                duxTextView2 = null;
            }
            i2 = 8;
            searchMusicIntermediateWrapper.LIZLLL(activity, null, this, editTextFV, imageView3, duxTextView2, true, false, false, this.y, null, false, null);
        } else {
            i2 = 8;
        }
        SearchMusicIntermediateWrapper searchMusicIntermediateWrapper2 = this.x;
        if (searchMusicIntermediateWrapper2 != null) {
            searchMusicIntermediateWrapper2.setVisibility(i2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(FV(), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.choosemusic.fragment.LyricChooseMusicFragment$initSearch$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, LyricChooseMusicFragment$initSearch$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(LyricChooseMusicFragment$initSearch$1 lyricChooseMusicFragment$initSearch$1, View view) {
                LyricChooseMusicFragment lyricChooseMusicFragment = lyricChooseMusicFragment$initSearch$1.a;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1281390jLC c1281390jLC = new C1281390jLC("lyric_choosemusic", "click", null);
                ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(lyricChooseMusicFragment$initSearch$1.a, 56);
                lyricChooseMusicFragment.getClass();
                OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"com.ss.android.ugc.aweme.search_lite_plugin"}, c1281390jLC);
                boolean zCheckPluginLoaded = OldPluginService.createIPluginServicebyMonsterPlugin(false).checkPluginLoaded("com.ss.android.ugc.aweme.search_lite_plugin");
                AsyncService asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
                if (zCheckPluginLoaded) {
                    lyricChooseMusicFragment.RV();
                    aLambdaS843S0100000_12.invoke();
                } else {
                    asyncServiceFrom.withDialog(context);
                    asyncServiceFrom.setSnapshot(c1281390jLC);
                    asyncServiceFrom.execute(new ALambdaS485S0200000_12(lyricChooseMusicFragment, (LyricChooseMusicFragment) aLambdaS843S0100000_12, (Function0<Unit>) 49)).onFailure(AFLambdaS365S0000000_12.get$arr$(172));
                    CrashlyticsWrapper.log("SearchInterceptor", "plugin load with dialog.");
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + lyricChooseMusicFragment$initSearch$1.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cho.fra.LyricChooseMusicFragment$initSearch$1", "com_ss_android_ugc_aweme_choosemusic_fragment_LyricChooseMusicFragment$initSearch$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        RV();
        if (TV()) {
            if (this.s == null) {
                this.s = new InterfaceC2250071CvK() { // from class: X.1DO4
                    @Override // X.InterfaceC2250071CvK
                    public final int LIZ() {
                        return 6;
                    }

                    @Override // X.InterfaceC2250071CvK
                    public final boolean LIZIZ() {
                        return false;
                    }

                    @Override // X.InterfaceC2250081CvL
                    public final void LIZJ(InterfaceC2250071CvK interfaceC2250071CvK) {
                    }

                    @Override // X.InterfaceC2250071CvK
                    public final int LIZLLL() {
                        return 2;
                    }

                    @Override // X.InterfaceC2250071CvK
                    public final String getSceneId() {
                        return "LyricChooseMusicFragment";
                    }
                };
            }
            ((IVoiceSceneService) this.f8898t.getValue()).LIZ(this.s);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC2258911DMw
    public final void PE(MusicBuzModel buzModel, Integer num, LogPbBean logPbBean, String str) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        PV(buzModel, LyricChooseMusicDataModel.CurMusicFrom.Search, num, logPbBean, str);
    }

    public final void PV(MusicBuzModel musicBuzModel, final LyricChooseMusicDataModel.CurMusicFrom curMusicFrom, Integer num, LogPbBean logPbBean, final String str) {
        MusicPlayerV2 musicPlayerV2 = this.q;
        if (musicPlayerV2 != null) {
            musicPlayerV2.LJ();
        }
        JV().d = musicBuzModel;
        ChooseMusicLyricRequest chooseMusicLyricRequestHV = HV();
        C1234190i74.LIZ.LJFF().LJIILL(BV(curMusicFrom), chooseMusicLyricRequestHV.getEnterFrom(), musicBuzModel.getMusic().getMid(), chooseMusicLyricRequestHV.getCreationId(), vV(curMusicFrom), wV(curMusicFrom), num, logPbBean, str, null, null, null, null);
        C1DQO c1dqo = this.f8897m;
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        c1dqo.LIZIZ(musicBuzModel, context, true, new C1DQW() { // from class: X.1DNE
            @Override // X.C1DQW
            public final void onShowLoading() {
                final LyricChooseMusicFragment lyricChooseMusicFragment = this.LIZ;
                Context context2 = lyricChooseMusicFragment.getContext();
                if (context2 != null) {
                    C1343890ky0 c1343890ky0 = DoubleBallLoadingDialog.Companion;
                    DoubleBallLoadingDialog.CancelType cancelType = DoubleBallLoadingDialog.CancelType.VISIBLE_AFTER_5S;
                    InterfaceC1655306Tk interfaceC1655306Tk = new InterfaceC1655306Tk() { // from class: X.1DNI
                        @Override // X.InterfaceC1655306Tk
                        public final void LIZ() {
                            MusicBuzModel musicBuzModel2 = lyricChooseMusicFragment.JV().d;
                            if (musicBuzModel2 != null) {
                                lyricChooseMusicFragment.f8897m.LIZ(musicBuzModel2);
                            }
                        }
                    };
                    c1343890ky0.getClass();
                    lyricChooseMusicFragment.l = C1343890ky0.LIZIZ(context2, cancelType, interfaceC1655306Tk);
                }
            }

            @Override // X.C1DQW
            public final void onProgress(int i) {
                DoubleBallLoadingDialog doubleBallLoadingDialog = this.LIZ.l;
                if (doubleBallLoadingDialog != null) {
                    doubleBallLoadingDialog.setProgress(i);
                }
            }

            @Override // X.C1DQW
            public final void LIZ(MusicBuzModel buzModel, String failedMsg) {
                Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                Intrinsics.checkNotNullParameter(failedMsg, "failedMsg");
                this.LIZ.JV().d = null;
                LyricChooseMusicFragment lyricChooseMusicFragment = this.LIZ;
                DoubleBallLoadingDialog doubleBallLoadingDialog = lyricChooseMusicFragment.l;
                if (doubleBallLoadingDialog != null) {
                    Intrinsics.checkNotNull(doubleBallLoadingDialog);
                    doubleBallLoadingDialog.dismiss();
                    lyricChooseMusicFragment.l = null;
                }
            }

            @Override // X.C1DQW
            public final void onSuccess(String musicFile, MusicBuzModel buzModel) {
                Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                this.LIZ.JV().d = null;
                LyricChooseMusicFragment lyricChooseMusicFragment = this.LIZ;
                DoubleBallLoadingDialog doubleBallLoadingDialog = lyricChooseMusicFragment.l;
                if (doubleBallLoadingDialog != null) {
                    Intrinsics.checkNotNull(doubleBallLoadingDialog);
                    doubleBallLoadingDialog.dismiss();
                    lyricChooseMusicFragment.l = null;
                }
                LyricChooseMusicFragment lyricChooseMusicFragment2 = this.LIZ;
                lyricChooseMusicFragment2.UV(new ALambdaS105S1300000_48(lyricChooseMusicFragment2, buzModel, curMusicFrom, str, 1), new ALambdaS321S0300000_48(this.LIZ, curMusicFrom, buzModel, 5));
            }
        });
    }

    @Override // X.InterfaceC2258911DMw
    public final void fM(String keyword, LogPbBean logPbBean, String enterMethod, String shootType, int i, int i2, String snapShortType, int i3) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(shootType, "shootType");
        Intrinsics.checkNotNullParameter(snapShortType, "snapShortType");
        ChooseMusicLyricRequest chooseMusicLyricRequestHV = HV();
        C1234190i74.LIZ.LJFF().LJIJJLI(chooseMusicLyricRequestHV.getCreationId(), chooseMusicLyricRequestHV.getEnterFrom(), keyword, logPbBean, enterMethod, shootType, i, i2, snapShortType, i3);
    }
}
