package com.ss.android.ugc.jingxuan.preview.video;

import X.C0QU0;
import X.C1362950lSk;
import X.C2274291DtI;
import X.C2301741EwT;
import X.C428370GkC;
import X.C470420IQb;
import X.C676260QXt;
import X.C677850Qbc;
import X.C677860Qbd;
import X.C680150QfK;
import X.C680170QfM;
import X.C723940SLd;
import X.InterfaceC680210QfQ;
import android.app.Activity;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.ies.nle.editor_jni.INLEListenerFirstFrame;
import com.bytedance.ies.nle.editor_jni.INLEListenerVideoOutput;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes47.dex */
public final class VideoPreviewUIComponent extends UISlotComponent<C0QU0, VideoPreviewScene, C2301741EwT, C1362950lSk> implements INLEListenerVideoOutput, INLEListenerFirstFrame, C0QU0, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final CreationData c;
    public final String d;
    public final NLEEditor e;
    public NLEMediaSessionPublic f;
    public long g;
    public float h;
    public long i;
    public boolean j;
    public long k;
    public Boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final User f14046m;
    public final Function0<C2301741EwT> n;
    public final Function0<C1362950lSk> o;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C2301741EwT> getDefaultStates() {
        return this.n;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1362950lSk> getSceneActions() {
        return this.o;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<VideoPreviewScene> getSceneInstance() {
        return new ALambdaS881S0100000_50(this, 452);
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C428370GkC.LIZIZ(this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerFirstFrame
    public final void LJIILLIIL() {
        postState(AFLambdaS410S0000000_50.get$arr$(94));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(VideoPreviewUIComponent.class, "coverEditData", "getCoverEditData()Lcom/ss/android/ugc/aweme/shortvideo/newcover/InfiniCoverEditData;", 0);
        Reflection.property1(propertyReference1Impl);
        p = new KProperty[]{propertyReference1Impl};
    }

    public final boolean isPlaying() {
        NLEPlayerState nLEPlayerStateState;
        INLEPlayer iNLEPlayerLJIIIIZZ;
        NLEMediaSessionPublic nLEMediaSessionPublic = this.f;
        if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
            nLEPlayerStateState = ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).state();
        } else {
            nLEPlayerStateState = null;
        }
        if (nLEPlayerStateState == NLEPlayerState.STARTED) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        this.l = Boolean.valueOf(isPlaying());
        pause();
    }

    public final void pause() {
        NLEMediaSessionPublic nLEMediaSessionPublic;
        INLEPlayer iNLEPlayerLJIIIIZZ;
        if (isPlaying() && (nLEMediaSessionPublic = this.f) != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).pause();
        }
    }

    public final void t0() {
        NLEMediaSessionPublic nLEMediaSessionPublic;
        INLEPlayer iNLEPlayerLJIIIIZZ;
        if (!isPlaying() && (nLEMediaSessionPublic = this.f) != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).play();
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        Boolean bool = this.l;
        if (bool != null) {
            if (bool.booleanValue()) {
                t0();
                postState(AFLambdaS410S0000000_50.get$arr$(96));
            } else {
                pause();
                postState(AFLambdaS410S0000000_50.get$arr$(95));
            }
        }
        this.l = null;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        INLEPlayer iNLEPlayerLJIIIIZZ2;
        INLEPlayer iNLEPlayerLJIIIIZZ3;
        this.j = true;
        s0(1.0f);
        super.onDestroy();
        C428370GkC.LIZJ(this);
        NLEMediaSessionPublic nLEMediaSessionPublic = this.f;
        if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ3 = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ3).LLILZ();
        }
        NLEMediaSessionPublic nLEMediaSessionPublic2 = this.f;
        if (nLEMediaSessionPublic2 != null && (iNLEPlayerLJIIIIZZ2 = nLEMediaSessionPublic2.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ2).S0();
        }
        NLEMediaSessionPublic nLEMediaSessionPublic3 = this.f;
        if (nLEMediaSessionPublic3 != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic3.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).destroy();
        }
        this.e.LIZLLL();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPageChange(C470420IQb state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.LIZ == 1) {
            t0();
            postState(AFLambdaS410S0000000_50.get$arr$(96));
        } else {
            pause();
        }
    }

    public final void s0(float f) {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        INLEPlayer iNLEPlayerLJIIIIZZ2;
        boolean z;
        String strRelease;
        if (!this.j) {
            if (f == 0.75f) {
                z = true;
            } else {
                z = false;
            }
            if (!z && f != 1.5f) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("已切换至 ");
                sb.append((int) f);
                sb.append(" 倍速");
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("已切换至 ");
                sb2.append(f);
                sb2.append(" 倍速");
                strRelease = StringBuilderCache.release(sb2);
            }
            Activity activityLJ = C2274291DtI.LJ(this);
            C677850Qbc c677850Qbc = new C677850Qbc();
            C677860Qbd c677860Qbd = c677850Qbc.LIZ;
            c677860Qbd.LJFF = 0;
            c677860Qbd.LJI = true;
            C676260QXt c676260QXt = new C676260QXt(17, 0.0d, 6);
            C677860Qbd c677860Qbd2 = c677850Qbc.LIZ;
            c677860Qbd2.LIZJ = c676260QXt;
            c677860Qbd2.LIZ = strRelease;
            CreativeStyleToastFactory.LIZ(activityLJ, c677850Qbc).show();
        }
        NLEMediaSessionPublic nLEMediaSessionPublic = this.f;
        if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ2 = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ2).pause();
        }
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = this.e.LJIIIZ().LJJJLL().LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
        Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
        while (it.hasNext()) {
            NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) it.next().LJJLIIIJILLIZJL());
            if (nLESegmentVideoDynamicCast != null) {
                nLESegmentVideoDynamicCast.setAbsSpeed((nLESegmentVideoDynamicCast.getAbsSpeed() * f) / this.h);
            }
        }
        long j = this.i;
        long j2 = (long) ((j * this.h) / f);
        TimeUnit timeUnit = TimeUnit.MICROSECONDS;
        this.k = timeUnit.toMillis(j);
        NLEMediaSessionPublic nLEMediaSessionPublic2 = this.f;
        if (nLEMediaSessionPublic2 != null) {
            Intrinsics.checkNotNull(nLEMediaSessionPublic2);
            this.g = timeUnit.toMillis((long) ((((NLEPlayerPublic) nLEMediaSessionPublic2.LJIIIIZZ()).getDuration() * this.h) / f));
        }
        this.h = f;
        C723940SLd.LIZ(this.e, true, null, 4);
        NLEMediaSessionPublic nLEMediaSessionPublic3 = this.f;
        if (nLEMediaSessionPublic3 != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic3.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).M0(j2, NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek);
        }
        t0();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerVideoOutput
    public final void LLLILZLLLI(int i, long j) {
        final long millis = TimeUnit.MICROSECONDS.toMillis(j);
        if (millis != this.k) {
            this.k = millis;
            this.i = j;
            if (i == 0 && isPlaying()) {
                postState(new Function1<C2301741EwT, C2301741EwT>() { // from class: com.ss.android.ugc.jingxuan.preview.video.VideoPreviewUIComponent$playTime$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ C2301741EwT invoke(C2301741EwT c2301741EwT) {
                        C2301741EwT postState = c2301741EwT;
                        Intrinsics.checkNotNullParameter(postState, "$this$postState");
                        return C2301741EwT.LIZ(postState, null, false, false, (int) ((millis / this.g) * 100), null, 223);
                    }
                });
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPreviewUIComponent(VideoPreviewRootScene parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        C680150QfK c680150QfKLIZ = C680170QfM.LIZ(diContainer, InfiniCoverEditData.class);
        this.b = c680150QfKLIZ;
        CreationData creationData = ((InfiniCoverEditData) c680150QfKLIZ.getValue(this, p[0])).getCreationData();
        this.c = creationData;
        this.d = ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) creationData.getEditorData().getPackData())).getNleString();
        this.e = new NLEEditor();
        this.h = 1.0f;
        this.k = -1L;
        User curUser = AccountService.LIZLLL().userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        this.f14046m = curUser;
        this.n = new ALambdaS881S0100000_50(this, 448);
        this.o = new ALambdaS881S0100000_50(this, 451);
    }
}
