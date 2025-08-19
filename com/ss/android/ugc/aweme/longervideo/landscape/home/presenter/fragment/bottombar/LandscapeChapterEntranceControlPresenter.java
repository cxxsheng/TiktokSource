package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.bottombar;

import X.C09DR;
import X.C1366190lXy;
import X.C1399070mP0;
import X.C21590019Up;
import X.C2300408t5;
import X.C2313608vD;
import X.C2315108vS;
import X.C2337208z1;
import X.C872460Y4j;
import X.C957003ht;
import X.InterfaceC1684230tow;
import X.InterfaceC21590319Us;
import X.InterfaceC2315508vW;
import X.InterfaceC2316108vc;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS42S0100000_4;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.chapter.FeedChapterNextButtonExperiment;
import com.ss.android.ugc.aweme.feed.experiment.ChapterReplayExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.ml.video.chapter.ChapterService;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS227S0300000_4;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes45.dex */
public final class LandscapeChapterEntranceControlPresenter extends LandscapeFragmentBasePresenter implements InterfaceC2315508vW, InterfaceC21590319Us {
    public DuxTextView u;
    public C2313608vD v;
    public DuxImageView w;
    public DuxTextView x;
    public View y;
    public final Lazy z;

    @Override // X.InterfaceC2315508vW
    public final InterfaceC21590319Us getCallBack() {
        return this;
    }

    @Override // X.InterfaceC2302308tO
    public final void onHide() {
    }

    @Override // X.InterfaceC2302308tO
    public final void onShow() {
    }

    @Override // X.InterfaceC2315508vW
    public final String getEventType() {
        return LLJZ().g1;
    }

    @Override // X.InterfaceC2315508vW
    public final void LJIIL() {
        LLJZIJLIL().V2.setValue(new C2300408t5());
    }

    @Override // X.InterfaceC21590319Us
    public final void LJIJJ() {
        InterfaceC2316108vc interfaceC2316108vcLIZ;
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (interfaceC2316108vcLIZ = interfaceC1684230tow.LIZ()) != null) {
            interfaceC2316108vcLIZ.LJFF();
        }
    }

    @Override // X.InterfaceC2315508vW
    public final Aweme getCurrentAweme() {
        LandscapeFeedItem landscapeFeedItem = this.l;
        if (landscapeFeedItem != null) {
            return landscapeFeedItem.getAweme();
        }
        return null;
    }

    @Override // X.InterfaceC21590319Us
    public final long getCurrentPosition() {
        if (LLJZIJLIL().e.getValue() != null) {
            return r0.intValue();
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        Aweme aweme;
        super.onUnBind();
        ChapterService chapterService = ChapterService.Companion.get();
        LandscapeFeedItem landscapeFeedItem = this.l;
        if (landscapeFeedItem != null) {
            aweme = landscapeFeedItem.getAweme();
        } else {
            aweme = null;
        }
        chapterService.LIZIZ(aweme);
    }

    @Override // X.InterfaceC21590319Us
    public final void seek(float f) {
        C09DR player;
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.seek(f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeChapterEntranceControlPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 420));
    }

    @Override // X.InterfaceC21590319Us
    public final Callable<C1399070mP0> LJ(float f) {
        InterfaceC2316108vc interfaceC2316108vcLIZ;
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (interfaceC2316108vcLIZ = interfaceC1684230tow.LIZ()) != null) {
            return interfaceC2316108vcLIZ.LJ(f);
        }
        return null;
    }

    @Override // X.InterfaceC21590319Us
    public final void LJJIL(float f) {
        Aweme aweme;
        Integer num;
        int iIntValue;
        NextLiveData<C1366190lXy> nextLiveData;
        LandscapeFeedItem landscapeFeedItem = this.l;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null && (num = aweme.duration) != null && (iIntValue = num.intValue()) > 0) {
            int i = (int) (iIntValue * f);
            C2337208z1 c2337208z1 = (C2337208z1) this.z.getValue();
            if (c2337208z1 != null && (nextLiveData = c2337208z1.d) != null) {
                C1366190lXy c1366190lXy = new C1366190lXy();
                c1366190lXy.LIZ = i;
                nextLiveData.postValue(c1366190lXy);
            }
            LLJZIJLIL().e.postValue(Integer.valueOf(i));
        }
    }

    @Override // X.InterfaceC21590319Us
    public final void LLIZLLLIL(LifecycleOwner owner, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // X.InterfaceC21590319Us
    public final void LLILLIZIL(LifecycleOwner owner, final Function1<? super Long, Unit> callback) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LLJZIJLIL().b.observe(owner, new C957003ht(new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.bottombar.LandscapeChapterEntranceControlPresenter$observerProgressChanged$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                callback.invoke(Long.valueOf(num.intValue()));
                return Unit.INSTANCE;
            }
        }));
        LLJZIJLIL().i.observe(getQContext().lifecycleOwner(), new C957003ht(new ALambdaS477S0200000_4(this, (LandscapeChapterEntranceControlPresenter) callback, (Function1<? super Long, Unit>) 82)));
    }

    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v77 */
    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        ?? LIZIZ;
        Aweme aweme;
        ?? moreChapterList;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(view, "view");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        LandscapeFeedItem landscapeFeedItem = this.l;
        Aweme aweme3 = null;
        if (landscapeFeedItem != null && (aweme2 = landscapeFeedItem.getAweme()) != null) {
            LIZIZ = C2315108vS.LIZIZ(aweme2);
        } else {
            LIZIZ = 0;
        }
        objectRef.element = LIZIZ;
        if (LIZIZ == 0 || LIZIZ.isEmpty()) {
            LandscapeFeedItem landscapeFeedItem2 = this.l;
            if (landscapeFeedItem2 != null && (aweme = landscapeFeedItem2.getAweme()) != null && (moreChapterList = aweme.getMoreChapterList()) != 0) {
                objectRef.element = moreChapterList;
            } else {
                return;
            }
        }
        this.u = (DuxTextView) getQuery().find(R.id._1wn_res_0x7f0ab552).viewNullable();
        this.w = (DuxImageView) getQuery().find(R.id.mp8).viewNullable();
        this.x = (DuxTextView) getQuery().find(R.id._2r2_res_0x7f0abae2).viewNullable();
        Iterable iterable = (Iterable) objectRef.element;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((ChapterInfo) it.next()).timestamp));
        }
        LLJZIJLIL().e.observe(getQContext().lifecycleOwner(), new C957003ht(new ALambdaS227S0300000_4((List) arrayList, (List<Integer>) this, (LandscapeChapterEntranceControlPresenter) objectRef, (Ref.ObjectRef<List<ChapterInfo>>) 28)));
        LLJZIJLIL().V1.observe(getQContext().lifecycleOwner(), new C957003ht(new ALambdaS477S0200000_4(this, (LandscapeChapterEntranceControlPresenter) objectRef, (Ref.ObjectRef<List<ChapterInfo>>) 81)), true);
        LLJLLL().B.observe(getQContext().lifecycleOwner(), new C957003ht(new ALambdaS888S0100000_4(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE)));
        View viewViewNullable = getQuery().viewNullable();
        if (viewViewNullable != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable, new ACListenerS18S0200000_4(viewViewNullable, this, 231));
        }
        LLJZIJLIL().v1.observe(getQContext().lifecycleOwner(), new C957003ht(new ALambdaS888S0100000_4(this, 515)));
        LLJZIJLIL().K.observe(getQContext().lifecycleOwner(), new C957003ht(new ALambdaS888S0100000_4(this, 516)), true);
        if (ChapterReplayExp.LIZ()) {
            LLJZ().B4.observe(getQContext().lifecycleOwner(), new C957003ht(new ALambdaS888S0100000_4(this, 517)), true);
        }
        ChapterService chapterService = ChapterService.Companion.get();
        LandscapeFeedItem landscapeFeedItem3 = this.l;
        if (landscapeFeedItem3 != null) {
            aweme3 = landscapeFeedItem3.getAweme();
        }
        chapterService.LIZLLL(aweme3, C872460Y4j.LIZ(getQContext()));
        this.y = getQuery().find(R.id.n74).viewNullable();
        if (((Boolean) FeedChapterNextButtonExperiment.LIZ.getValue()).booleanValue()) {
            getQuery().find(R.id.r_m_res_0x7f0a7865).visible();
            View view2 = this.y;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            DuxTextView duxTextView = this.x;
            if (duxTextView != null) {
                duxTextView.setVisibility(0);
            }
            ViewGroup viewGroup = (ViewGroup) getQuery().find(R.id.ouj).viewNullable();
            DuxTextView duxTextView2 = this.x;
            if (duxTextView2 != null && viewGroup != null) {
                C21590019Up.LIZ(true, viewGroup, duxTextView2);
            }
            DuxTextView duxTextView3 = this.x;
            if (duxTextView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView3, new ACListenerS42S0100000_4(this, 401));
                return;
            }
            return;
        }
        getQuery().find(R.id.r_m_res_0x7f0a7865).gone();
    }
}
