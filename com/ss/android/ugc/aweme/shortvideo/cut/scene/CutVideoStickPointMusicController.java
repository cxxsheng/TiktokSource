package com.ss.android.ugc.aweme.shortvideo.cut.scene;

import X.AbstractC2182261AMb;
import X.C08NF;
import X.C1879590yu2;
import X.C1900810zSG;
import X.C1AML;
import X.C1AO0;
import X.C1AOG;
import X.C1AOH;
import X.C2182251AMa;
import X.C2268221DjV;
import X.C676810QZw;
import X.InterfaceC1879520ytv;
import X.InterfaceC1900410zRc;
import X.InterfaceC2182281AMd;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicRequest;
import com.ss.android.ugc.aweme.music.model.RecommendForChooseMusic;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.MusicRecommendControl;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoStickPointMusicController;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMonitorHelper;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.OpenChooseMusicParam;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CutVideoStickPointMusicController implements C1AML {
    public final AbstractC2182261AMb LIZ;
    public final ArrayList<AVMusic> LIZIZ;
    public final Activity LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public int LJFF;
    public int LJI;
    public boolean LJII;
    public InterfaceC2182281AMd LJIIIIZZ;
    public String LJIIIZ;
    public boolean LJIIJ;
    public AVMusic LJIIJJI;
    public int LJIIL;
    public final CutVideoViewModel LJIILIIL;
    public final C2182251AMa LJIILJJIL;

    @Override // X.C1AML
    public final AVMusic getCurSelectMusic() {
        AVMusic aVMusic = this.LJIIJJI;
        if (aVMusic == null) {
            if (C676810QZw.LIZ(this.LIZIZ)) {
                return null;
            }
            AbstractC2182261AMb abstractC2182261AMb = this.LIZ;
            Intrinsics.checkNotNull(abstractC2182261AMb);
            return LIZLLL(abstractC2182261AMb.LLLLLIL());
        }
        return aVMusic;
    }

    public final void LJI() {
        this.LJIILIIL.dl1().LJJ = false;
        this.LJIILIIL.dl1().LJIL = 0;
        this.LJIILIIL.dl1().LJJI = false;
        this.LJIILIIL.dl1().LJJIFFI = null;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [X.1AMc] */
    public final void LJ() {
        List<VideoSegment> listLJIIIIZZ;
        StringBuilder sb = new StringBuilder();
        InterfaceC2182281AMd interfaceC2182281AMd = this.LJIIIIZZ;
        if (interfaceC2182281AMd != null) {
            listLJIIIIZZ = interfaceC2182281AMd.LJIIIIZZ();
        } else {
            listLJIIIIZZ = null;
        }
        final int i = 0;
        if (!C676810QZw.LIZ(listLJIIIIZZ) && listLJIIIIZZ != null) {
            int size = listLJIIIIZZ.size();
            while (i < size) {
                sb.append(listLJIIIIZZ.get(i).c);
                if (i < size - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                i++;
            }
            i = size;
        }
        InterfaceC2182281AMd interfaceC2182281AMd2 = this.LJIIIIZZ;
        if (interfaceC2182281AMd2 != null) {
            interfaceC2182281AMd2.LIZLLL();
        }
        final String string = sb.toString();
        final ?? r3 = new InterfaceC1900410zRc() { // from class: X.1AMc
            @Override // X.InterfaceC1900410zRc
            public final void onFailed() {
                InterfaceC2182281AMd interfaceC2182281AMd3 = this.LIZ.LJIIIIZZ;
                if (interfaceC2182281AMd3 != null) {
                    interfaceC2182281AMd3.LJI();
                }
            }

            @Override // X.InterfaceC1900410zRc
            public final void LIZ(List<? extends AVMusic> list) {
                if (C676810QZw.LIZ(list)) {
                    InterfaceC2182281AMd interfaceC2182281AMd3 = this.LIZ.LJIIIIZZ;
                    if (interfaceC2182281AMd3 != null) {
                        interfaceC2182281AMd3.LJI();
                        return;
                    }
                    return;
                }
                CutVideoStickPointMusicController cutVideoStickPointMusicController = this.LIZ;
                Intrinsics.checkNotNull(list);
                cutVideoStickPointMusicController.LJFF(CollectionsKt___CollectionsKt.toMutableList((Collection) list));
            }
        };
        Task.callInBackground(new Callable() { // from class: X.0SAl
            @Override // java.util.concurrent.Callable
            public final Object call() {
                try {
                    return C2268221DjV.LIZ().LJLJLLL().LJIIJ(i, string);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.sti2.StickPointManager$getStickPointMusicList$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    StickPointMonitorHelper.LJ(false, e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return null;
                }
            }
        }).continueWith(new Continuation() { // from class: X.0zRb
            public final /* synthetic */ C1901110zSk b = C1901110zSk.LIZ;

            @Override // bolts.Continuation
            public final Object then(Task<List<AVMusic>> task) {
                if (task != null && task.getResult() != null) {
                    if (C676810QZw.LIZ(task.getResult())) {
                        InterfaceC1900410zRc interfaceC1900410zRc = r3;
                        if (interfaceC1900410zRc != null) {
                            new Exception();
                            interfaceC1900410zRc.onFailed();
                        }
                    } else {
                        List<AVMusic> result = task.getResult();
                        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) result);
                        Iterator it = mutableList.iterator();
                        while (it.hasNext()) {
                            C1900810zSG.LJIIIIZZ((AVMusic) it.next());
                        }
                        InterfaceC1900410zRc interfaceC1900410zRc2 = r3;
                        if (interfaceC1900410zRc2 != null) {
                            C1901110zSk c1901110zSk = this.b;
                            int i2 = i;
                            c1901110zSk.getClass();
                            interfaceC1900410zRc2.LIZ(C1901110zSk.LIZ(i2, mutableList, true));
                        }
                        StickPointMonitorHelper.LJ(true, null);
                        return null;
                    }
                } else {
                    InterfaceC1900410zRc interfaceC1900410zRc3 = r3;
                    if (interfaceC1900410zRc3 != null) {
                        new Exception();
                        interfaceC1900410zRc3.onFailed();
                        return null;
                    }
                }
                return null;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public final void LJII(InterfaceC2182281AMd listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIIIIZZ = listener;
    }

    @Override // X.C1AML
    public final void LIZ(List<AVMusic> list) {
        if (C676810QZw.LIZ(list)) {
            LJ();
        } else {
            LJFF(list);
        }
    }

    public final void LIZJ(AVMusic aVMusic) {
        InterfaceC2182281AMd interfaceC2182281AMd = this.LJIIIIZZ;
        if (interfaceC2182281AMd != null) {
            interfaceC2182281AMd.LJII();
        }
        this.LJII = true;
        CompositeDisposable compositeDisposable = C1879590yu2.LIZ;
        C1879590yu2.LIZJ(this.LIZJ, aVMusic, new InterfaceC1879520ytv() { // from class: X.1AMZ
            @Override // X.InterfaceC1879520ytv
            public final void LIZIZ(AVMusic aVMusic2, boolean z) {
                if (!z) {
                    CutVideoStickPointMusicController cutVideoStickPointMusicController = this.LIZ;
                    InterfaceC2182281AMd interfaceC2182281AMd2 = cutVideoStickPointMusicController.LJIIIIZZ;
                    if (interfaceC2182281AMd2 != null) {
                        interfaceC2182281AMd2.LJ(null, 0, "");
                    }
                    cutVideoStickPointMusicController.LJII = false;
                    cutVideoStickPointMusicController.LJ = false;
                    InterfaceC2182281AMd interfaceC2182281AMd3 = cutVideoStickPointMusicController.LJIIIIZZ;
                    if (interfaceC2182281AMd3 != null) {
                        interfaceC2182281AMd3.LIZIZ();
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
            @Override // X.InterfaceC1879520ytv
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(com.ss.android.ugc.aweme.shortvideo.AVMusic r7, boolean r8) {
                /*
                    Method dump skipped, instructions count: 274
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1AMZ.LIZ(com.ss.android.ugc.aweme.shortvideo.AVMusic, boolean):void");
            }
        });
    }

    public final AVMusic LIZLLL(int i) {
        if (C676810QZw.LIZ(this.LIZIZ) || i < 0 || i >= this.LIZIZ.size()) {
            return null;
        }
        return this.LIZIZ.get(i);
    }

    public final void LJFF(List<AVMusic> list) {
        InterfaceC2182281AMd interfaceC2182281AMd = this.LJIIIIZZ;
        if (interfaceC2182281AMd != null) {
            interfaceC2182281AMd.LIZ();
        }
        AbstractC2182261AMb abstractC2182261AMb = this.LIZ;
        Intrinsics.checkNotNull(abstractC2182261AMb);
        abstractC2182261AMb.LLLLJI();
        ArrayList<AVMusic> arrayList = this.LIZIZ;
        Intrinsics.checkNotNull(list);
        arrayList.addAll(list);
        this.LIZ.LLLLLJIL(list);
        LIZIZ(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1AMe] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1AMa] */
    public CutVideoStickPointMusicController(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList<AVMusic> arrayList = new ArrayList<>();
        this.LIZIZ = arrayList;
        Activity activity = (Activity) context;
        this.LIZJ = activity;
        this.LJFF = -1;
        this.LJI = -1;
        this.LJIIIZ = "sync_page_recommend";
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ = C1AO0.LIZ((FragmentActivity) activity).LIZ(CutVideoViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ, "get(...)");
        this.LJIILIIL = (CutVideoViewModel) jediViewModelLIZ;
        this.LIZ = C2268221DjV.LIZ().LJLJLLL().LJIJJ(arrayList, new C08NF() { // from class: X.1AMe
            @Override // X.C08NF
            public final void LIZ(int i, View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                CutVideoStickPointMusicController cutVideoStickPointMusicController = this.a;
                if (!cutVideoStickPointMusicController.LJII) {
                    cutVideoStickPointMusicController.LJIIJ = true;
                    cutVideoStickPointMusicController.LJFF = i;
                    AbstractC2182261AMb abstractC2182261AMb = cutVideoStickPointMusicController.LIZ;
                    if ((abstractC2182261AMb == null || abstractC2182261AMb.LLLLLIL() != i) && i != -1) {
                        cutVideoStickPointMusicController.LJI();
                    }
                    this.a.LIZIZ(i);
                    this.a.LJIIIZ = "sync_page_recommend";
                }
            }
        });
        this.LJIILJJIL = new C1AOG() { // from class: X.1AMa
            @Override // X.C1AOG
            public final void O(int i) {
                this.LIZ.LIZLLL = i;
            }

            @Override // X.C1AOG
            public final void LIZ(int i, AVMusic aVMusic) {
                CutVideoStickPointMusicController cutVideoStickPointMusicController = this.LIZ;
                cutVideoStickPointMusicController.LJIIJ = true;
                cutVideoStickPointMusicController.LJIIIZ = "sync_page_favorite";
                cutVideoStickPointMusicController.LJI();
                AbstractC2182261AMb abstractC2182261AMb = this.LIZ.LIZ;
                if (abstractC2182261AMb != null) {
                    abstractC2182261AMb.LLLLLLJ(-1, false);
                }
                InterfaceC2182281AMd interfaceC2182281AMd = this.LIZ.LJIIIIZZ;
                if (interfaceC2182281AMd != null) {
                    interfaceC2182281AMd.LJ(null, 0, "");
                }
                InterfaceC2182281AMd interfaceC2182281AMd2 = this.LIZ.LJIIIIZZ;
                if (interfaceC2182281AMd2 != null) {
                    interfaceC2182281AMd2.LJIIIZ();
                }
                this.LIZ.LIZJ(aVMusic);
                CutVideoStickPointMusicController cutVideoStickPointMusicController2 = this.LIZ;
                cutVideoStickPointMusicController2.LJFF = i;
                cutVideoStickPointMusicController2.LJIIJJI = aVMusic;
            }
        };
    }

    public final void LIZIZ(int i) {
        String shootWay;
        String creationId;
        String id;
        if (i == -1) {
            this.LJIIIZ = "sync_page_lib ";
            RecommendForChooseMusic recommendForChooseMusicLIZ = MusicRecommendControl.LIZ(4, false);
            String type = null;
            OpenChooseMusicParam openChooseMusicParam = new OpenChooseMusicParam(false, this.LJIILIIL.dl1().LJIL, false, null, false, false, null, null, null);
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_stick_point", true);
            bundle.putSerializable("ext_open_choose_music_param", openChooseMusicParam);
            bundle.putSerializable("music_start_time", Integer.valueOf(openChooseMusicParam.getMusicStartTime()));
            bundle.putSerializable("is_recommend_clip", Boolean.valueOf(openChooseMusicParam.isRecommendClip()));
            bundle.putString("music_edited_from", "sync_change_music");
            bundle.putInt("stick_point_music_cut_time", C1900810zSG.LJI());
            C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
            Activity activity = this.LIZJ;
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentActivity fragmentActivity = (FragmentActivity) activity;
            AVChooseMusicRequest aVChooseMusicRequest = new AVChooseMusicRequest();
            String string = this.LIZJ.getString(R.string.__res_0x7f11113d);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            aVChooseMusicRequest.LJLJJLL(string);
            aVChooseMusicRequest.LJJJJLI(this.LIZJ.getString(R.string.__res_0x7f11079a));
            aVChooseMusicRequest.LJJLIIIJLLLLLLLZ(0);
            aVChooseMusicRequest.LJJJJJ(bundle);
            EditReportModel editReportModel = this.LJIILIIL.dl1().LJJIIJ;
            String extra = null;
            if (editReportModel != null) {
                shootWay = editReportModel.getShootWay();
            } else {
                shootWay = null;
            }
            aVChooseMusicRequest.LJLILLLLZI(shootWay);
            EditContextModel editContextModel = this.LJIILIIL.dl1().LJJIII;
            if (editContextModel != null) {
                creationId = editContextModel.getCreationId();
            } else {
                creationId = null;
            }
            aVChooseMusicRequest.LJJJLIIL(creationId);
            aVChooseMusicRequest.LJLIIIL(this.LJIIJJI);
            aVChooseMusicRequest.LJJJJJL(false);
            aVChooseMusicRequest.LJJJJLI(this.LIZJ.getString(R.string.__res_0x7f118751));
            aVChooseMusicRequest.LJJJLL(C1900810zSG.LJI());
            if (recommendForChooseMusicLIZ != null) {
                id = recommendForChooseMusicLIZ.getId();
            } else {
                id = null;
            }
            aVChooseMusicRequest.LJJZZIII(id);
            if (recommendForChooseMusicLIZ != null) {
                type = recommendForChooseMusicLIZ.getType();
            }
            aVChooseMusicRequest.LJL(type);
            if (recommendForChooseMusicLIZ != null) {
                extra = recommendForChooseMusicLIZ.getExtra();
            }
            aVChooseMusicRequest.LJJZZI(extra);
            aVChooseMusicRequest.LJLIIL(this.LJIILIIL.dl1().LJIL);
            aVChooseMusicRequest.LJJL("video_edit_page");
            c1aohLJLJLLL.LJJIFFI(fragmentActivity, aVChooseMusicRequest, new ALambdaS930S0100000_46(this, 754), new ALambdaS877S0100000_46(this, 976));
            InterfaceC2182281AMd interfaceC2182281AMd = this.LJIIIIZZ;
            if (interfaceC2182281AMd != null) {
                interfaceC2182281AMd.LJFF();
            }
            this.LJ = true;
            return;
        }
        this.LJIIIZ = "sync_page_recommend";
        AVMusic aVMusicLIZLLL = LIZLLL(i);
        if (this.LJIIL == this.LJIILIIL.dl1().LJIL) {
            AbstractC2182261AMb abstractC2182261AMb = this.LIZ;
            Intrinsics.checkNotNull(abstractC2182261AMb);
            if (abstractC2182261AMb.LLLLLIL() == this.LIZ.LLLLLILLIL() && this.LIZ.LLLLLIL() == i) {
                return;
            }
        }
        AbstractC2182261AMb abstractC2182261AMb2 = this.LIZ;
        Intrinsics.checkNotNull(abstractC2182261AMb2);
        abstractC2182261AMb2.LLLLLL(i, false);
        this.LIZ.LLLLL();
        InterfaceC2182281AMd interfaceC2182281AMd2 = this.LJIIIIZZ;
        if (interfaceC2182281AMd2 != null) {
            interfaceC2182281AMd2.LJIIIZ();
        }
        LIZJ(aVMusicLIZLLL);
    }
}
