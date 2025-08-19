package com.ss.android.ugc.aweme.tools.infini.music.soundeffect;

import X.C1DUQ;
import X.C1DUS;
import X.C1DUU;
import X.C1DUV;
import X.C1DUW;
import X.C1DUY;
import X.C725230SQc;
import X.InterfaceC1344650kzE;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS135S0100000_48;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.music.soundeffect.SoundEffectListFragment;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class SoundEffectListFragment extends Fragment implements SceneInterface {
    public C1DUY c;
    public C1DUQ e;
    public RecyclerView g;
    public C1DUS h;
    public MusicBuzModel j;
    public C725230SQc d = new C725230SQc("", "");
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 599));
    public final C1DUV k = new C1DUV();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/tools/infini/music/soundeffect/SoundEffectListFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SoundEffectListFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        refreshData();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PanelState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PanelState[] $VALUES;
        public static final PanelState Default;
        public static final PanelState HasData;
        public static final PanelState Loading;
        public static final PanelState NoData;
        public static final PanelState NoNetwork;

        public static EnumEntries<PanelState> getEntries() {
            return $ENTRIES;
        }

        public static PanelState[] values() {
            return (PanelState[]) $VALUES.clone();
        }

        static {
            PanelState panelState = new PanelState("Default", 0);
            Default = panelState;
            PanelState panelState2 = new PanelState("Loading", 1);
            Loading = panelState2;
            PanelState panelState3 = new PanelState("NoNetwork", 2);
            NoNetwork = panelState3;
            PanelState panelState4 = new PanelState("NoData", 3);
            NoData = panelState4;
            PanelState panelState5 = new PanelState("HasData", 4);
            HasData = panelState5;
            PanelState[] panelStateArr = {panelState, panelState2, panelState3, panelState4, panelState5};
            $VALUES = panelStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(panelStateArr);
        }

        public static PanelState valueOf(String str) {
            return (PanelState) Enum.valueOf(PanelState.class, str);
        }

        public PanelState(String str, int i) {
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1DUS c1dus = this.h;
        if (c1dus != null) {
            SoundEffectPlayHelper soundEffectPlayHelper = c1dus.k;
            C1DUU callback = c1dus.q;
            soundEffectPlayHelper.getClass();
            Intrinsics.checkNotNullParameter(callback, "callback");
            ((ArrayList) soundEffectPlayHelper.LIZLLL).remove(callback);
        }
    }

    public final void refreshData() {
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        View viewLIZIZ = this.k.LIZIZ(PanelState.Loading);
        if ((viewLIZIZ instanceof DoubleColorBallAnimationView) && (doubleColorBallAnimationView = (DoubleColorBallAnimationView) viewLIZIZ) != null) {
            doubleColorBallAnimationView.startAnimate();
        }
        C1DUQ c1duq = this.e;
        if (c1duq != null) {
            String strLIZ = this.d.LIZ();
            Intrinsics.checkNotNull(strLIZ);
            Observable<ArrayList<MusicBuzModel>> observableH10 = c1duq.h10(strLIZ, true, false);
            if (observableH10 != null) {
                observableH10.subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 479), 103), new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 480), 103));
            }
        }
    }

    public final void uV(MusicBuzModel musicBuzModel) {
        RecyclerView.LayoutManager layoutManager;
        LinearLayoutManager linearLayoutManager;
        Collection collection;
        RecyclerView.LayoutManager layoutManager2;
        LinearLayoutManager linearLayoutManager2;
        Intrinsics.checkNotNullParameter(musicBuzModel, "musicBuzModel");
        if (!isResumed()) {
            this.j = musicBuzModel;
            return;
        }
        C1DUS c1dus = this.h;
        if (c1dus != null && (collection = c1dus.i) != null) {
            int i = 0;
            for (Object obj : collection) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(((MusicBuzModel) obj).getMusic().getMid(), musicBuzModel.getMusic().getMid())) {
                    RecyclerView recyclerView = this.g;
                    if (recyclerView != null) {
                        layoutManager2 = recyclerView.getLayoutManager();
                    } else {
                        layoutManager2 = null;
                    }
                    if ((layoutManager2 instanceof LinearLayoutManager) && (linearLayoutManager2 = (LinearLayoutManager) layoutManager2) != null) {
                        linearLayoutManager2.scrollToPositionWithOffset(i, 0);
                    }
                    this.j = null;
                    return;
                }
                i = i2;
            }
        }
        C1DUS c1dus2 = this.h;
        if (c1dus2 != null) {
            c1dus2.s = musicBuzModel;
            c1dus2.i.add(0, musicBuzModel);
            c1dus2.notifyItemInserted(0);
        }
        RecyclerView recyclerView2 = this.g;
        if (recyclerView2 != null) {
            layoutManager = recyclerView2.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            linearLayoutManager.scrollToPositionWithOffset(0, 0);
        }
        this.j = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2100, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ypv);
        this.g = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            C1DUS c1dus = null;
            C1DUW c1duw = null;
            if (this.f.getValue() != null) {
                SoundEffectPlayHelper soundEffectPlayHelper = (SoundEffectPlayHelper) this.f.getValue();
                Intrinsics.checkNotNull(soundEffectPlayHelper);
                String strLIZ = this.d.LIZ();
                if (strLIZ == null) {
                    strLIZ = "";
                }
                final C1DUS c1dus2 = new C1DUS(soundEffectPlayHelper, strLIZ);
                c1dus2.g = new InterfaceC1344650kzE() { // from class: X.1DUR
                    @Override // X.InterfaceC1344650kzE
                    public final void loadMore() {
                        C1DUQ c1duq;
                        Observable<ArrayList<MusicBuzModel>> observableCj;
                        SoundEffectListFragment soundEffectListFragment = this.LIZ;
                        C1DUQ c1duq2 = soundEffectListFragment.e;
                        if (c1duq2 != null) {
                            String strLIZ2 = soundEffectListFragment.d.LIZ();
                            if (strLIZ2 == null) {
                                strLIZ2 = "";
                            }
                            if (!c1duq2.g81(strLIZ2)) {
                                return;
                            }
                        }
                        SoundEffectListFragment soundEffectListFragment2 = this.LIZ;
                        String strLIZ3 = soundEffectListFragment2.d.LIZ();
                        if (strLIZ3 != null && (c1duq = soundEffectListFragment2.e) != null && (observableCj = c1duq.cj(strLIZ3)) != null) {
                            observableCj.subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(soundEffectListFragment2, 477), 103), new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(soundEffectListFragment2, 478), 103));
                        }
                        c1dus2.showLoadMoreLoading();
                    }
                };
                c1dus2.n = this.g;
                C1DUY c1duy = this.c;
                if (c1duy != null) {
                    c1duw = new C1DUW(new C1DUY() { // from class: X.1DUX
                        @Override // X.C1DUY
                        public final void LIZJ(MusicBuzModel musicBuzModel, boolean z, String msg) {
                            Intrinsics.checkNotNullParameter(musicBuzModel, "musicBuzModel");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            if (z) {
                                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f112620, this.LIZ.getContext());
                            }
                        }
                    }, c1duy);
                }
                c1dus2.f4700m = c1duw;
                this.h = c1dus2;
                c1dus = c1dus2;
            }
            recyclerView.setAdapter(c1dus);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bl9);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 4278));
        }
        C1DUV c1duv = this.k;
        PanelState panelState = PanelState.Default;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ypv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        c1duv.LIZ(panelState, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        PanelState panelState2 = PanelState.Loading;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pw4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        c1duv.LIZ(panelState2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        PanelState panelState3 = PanelState.NoNetwork;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.r_6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        c1duv.LIZ(panelState3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        PanelState panelState4 = PanelState.NoData;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.r_t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        c1duv.LIZ(panelState4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        PanelState panelState5 = PanelState.HasData;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ypv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        c1duv.LIZ(panelState5, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
