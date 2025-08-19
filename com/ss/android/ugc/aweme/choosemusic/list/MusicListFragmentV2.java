package com.ss.android.ugc.aweme.choosemusic.list;

import X.C1234190i74;
import X.C1DNW;
import X.C1DQ2;
import X.C1DQ8;
import X.C1DQO;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.util.FontName;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.choosemusic.list.MusicListFragmentV2;
import com.ss.android.ugc.aweme.music.biz.MusicPlayerV2;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.new_model.MusicPassThroughResult;
import com.ss.android.ugc.aweme.music.uipack.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.music.uipack.adapter.ChooseMusicRapidAdapter;
import com.ss.android.ugc.aweme.music.uipack.adapter.viewholder.ChooseMusicGeneralViewHolder;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class MusicListFragmentV2 extends Fragment implements SceneInterface {
    public static final /* synthetic */ int n = 0;
    public DmtTextView c;
    public RecyclerView e;
    public DoubleBallLoadingDialog f;
    public MusicListRequest h;
    public MusicPlayerV2 l;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 189));
    public final C1DQO g = new C1DQO();
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(71));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 66));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8904m = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 65));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/choosemusic/list/MusicListFragmentV2";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MusicListFragmentV2";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, Resources.NotFoundException, SecurityException {
        super.onPause();
        zV(false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        MusicPlayerV2 musicPlayerV2 = this.l;
        if (musicPlayerV2 != null) {
            musicPlayerV2.LJII();
        }
    }

    public final ChooseMusicRapidAdapter uV() {
        return (ChooseMusicRapidAdapter) this.f8904m.getValue();
    }

    public final DmtStatusView vV() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtStatusView) value;
    }

    public final MusicListRequest wV() {
        MusicListRequest musicListRequest = this.h;
        if (musicListRequest != null) {
            return musicListRequest;
        }
        Intrinsics.throwUninitializedPropertyAccessException("musicListRequest");
        return null;
    }

    public final MusicListDataModel xV() {
        return (MusicListDataModel) this.k.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(final Context context) {
        Serializable serializable;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable(MusicListRequest.class.getName());
        } else {
            serializable = null;
        }
        MusicListRequest musicListRequest = (MusicListRequest) serializable;
        if (musicListRequest == null) {
            AV(0, null, false);
            ((Activity) context).finish();
            return;
        }
        this.h = musicListRequest;
        MusicPlayerV2 musicPlayerV2 = new MusicPlayerV2(context, "music_common_list");
        this.l = musicPlayerV2;
        Intrinsics.checkNotNull(musicPlayerV2);
        musicPlayerV2.LIZLLL = new C1DQ8() { // from class: X.1DN3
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
                this.a.zV(true);
            }

            @Override // X.C1DQ8
            public final void LJ() throws Resources.NotFoundException {
                MusicBuzModel musicBuzModel = this.a.xV().d;
                if (musicBuzModel != null) {
                    MusicListFragmentV2 musicListFragmentV2 = this.a;
                    ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolderLLLLLILLIL = musicListFragmentV2.uV().LLLLLILLIL(musicBuzModel);
                    if (chooseMusicGeneralViewHolderLLLLLILLIL != null) {
                        chooseMusicGeneralViewHolderLLLLLILLIL.O(false, true);
                    }
                    musicListFragmentV2.uV().n = musicBuzModel;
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
                this.a.zV(false);
            }
        };
    }

    public final void zV(boolean z) throws Resources.NotFoundException {
        int iLIZ;
        Integer numValueOf;
        MusicPlayerV2 musicPlayerV2 = this.l;
        if (musicPlayerV2 != null) {
            musicPlayerV2.LJ();
        }
        MusicBuzModel musicBuzModel = xV().d;
        if (musicBuzModel != null) {
            ChooseMusicRequest chooseMusicRequest = wV().getChooseMusicRequest();
            if (chooseMusicRequest != null) {
                C1DNW c1dnwLJFF = C1234190i74.LIZ.LJFF();
                if (z) {
                    MusicPlayerV2 musicPlayerV22 = this.l;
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
                    MusicPlayerV2 musicPlayerV23 = this.l;
                    if (musicPlayerV23 != null) {
                        iLIZ = musicPlayerV23.LIZ();
                        numValueOf = Integer.valueOf(iLIZ);
                    }
                    numValueOf = null;
                }
                c1dnwLJFF.LJJIIZI(String.valueOf(numValueOf), "change_music_page_detail", chooseMusicRequest.getEnterFrom(), musicBuzModel.getMusic().getMid(), chooseMusicRequest.getCreationId(), wV().getMusicClassId(), wV().getMusicClassName());
            }
            ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolderLLLLLILLIL = uV().LLLLLILLIL(musicBuzModel);
            if (chooseMusicGeneralViewHolderLLLLLILLIL != null) {
                chooseMusicGeneralViewHolderLLLLLILLIL.O(false, false);
            }
            uV().n = null;
        }
        xV().d = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        xV().Yk1();
    }

    public final void AV(int i, MusicBuzModel musicBuzModel, boolean z) {
        Intent intent = new Intent();
        MusicPassThroughResult musicPassThroughResult = new MusicPassThroughResult();
        musicPassThroughResult.setSelectMusic(musicBuzModel);
        musicPassThroughResult.setStartTime(i);
        musicPassThroughResult.setLoopSwitchOn(z);
        if (musicBuzModel != null) {
            musicPassThroughResult.setMusicOrigin("list");
        }
        intent.putExtra(MusicPassThroughResult.class.getName(), musicPassThroughResult);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(-1, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d129d, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.back_btn), new ACListenerS40S0100000_2(this, 1548));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(dmtTextView, "<set-?>");
        this.c = dmtTextView;
        RecyclerView recyclerView = null;
        dmtTextView.setText(wV().getMusicClassName());
        DmtTextView dmtTextView2 = this.c;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitleTextView");
            dmtTextView2 = null;
        }
        dmtTextView2.setFontType(FontName.BOLD);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wm0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        RecyclerView recyclerView2 = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(recyclerView2, "<set-?>");
        this.e = recyclerView2;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        RecyclerView recyclerView3 = this.e;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRecyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView4 = this.e;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRecyclerView");
            recyclerView4 = null;
        }
        recyclerView4.setAdapter(uV());
        RecyclerView recyclerView5 = this.e;
        if (recyclerView5 != null) {
            recyclerView = recyclerView5;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("contentRecyclerView");
        }
        recyclerView.addItemDecoration(new MusicListFragmentV2$initList$1(this));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
