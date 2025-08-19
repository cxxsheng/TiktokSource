package com.ss.android.ugc.aweme.tools.infini.subtitle.work;

import X.C0SPH;
import X.C1894850zIe;
import X.C1AOH;
import X.C1AOI;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680170QfM;
import X.C692300Qyv;
import X.C738590SrO;
import X.C759160TjT;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC719630S4o;
import X.InterfaceC738570SrM;
import Y.ACallableS1S1010000_17;
import Y.ACallableS404S0100000_17;
import Y.AContinuationS0S1110100_17;
import Y.AContinuationS29S0210000_17;
import android.os.Looper;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.UploaderService;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleExtentionsKt;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleMobExtKt;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt;
import com.ss.android.ugc.aweme.tools.infini.subtitle.work.InfiniSubtitleWorkerComponent;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS15S1110000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class InfiniSubtitleWorkerComponent extends LogicComponent<InterfaceC719630S4o> implements InterfaceC719630S4o, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer a;
    public final InfiniSubtitleWorkerComponent b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public int g;
    public C1894850zIe h;
    public final TransmitHandler i;
    public String j;
    public ArrayList<UtteranceWithWords> k;
    public InterfaceC738570SrM l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13525m;

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniSubtitleWorkerComponent";
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.c.getValue(this, n[0]);
    }

    public final C0SPH s0() {
        return (C0SPH) this.f.getValue(this, n[3]);
    }

    public final InfiniSubtitleDataComponent t0() {
        return (InfiniSubtitleDataComponent) this.e.getValue(this, n[2]);
    }

    public final void cancel() {
        this.h.cancel();
        this.h = new C1894850zIe();
        QmiHandler.removeCallbacksAndMessages2(this.i, null);
    }

    public final int D0() {
        return ((EditStickerAdaptApi) this.d.getValue(this, n[1])).jy().getEditor().LJJLIIIJ(t0().x0().getData().getUuid());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSubtitleWorkerComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSubtitleWorkerComponent.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniSubtitleWorkerComponent.class, "infiniSubtitleDataApi", "getInfiniSubtitleDataApi()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/work/InfiniSubtitleDataComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniSubtitleWorkerComponent.class, "advanceEditorApi", "getAdvanceEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public final void x0(final boolean z) {
        C738590SrO.LIZJ.LJIIJ("request subtitle - requestUploadAuthKey start");
        this.j = null;
        this.k.clear();
        Futures.addCallback(new UploaderService(0).LIZLLL(null), new FutureCallback<Object>() { // from class: X.0SrK
            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onSuccess(Object obj) {
                C738590SrO.LIZJ.LJIIJ("request subtitle - requestUploadAuthKey succeed");
                this.LIZ.z0(z);
                InterfaceC738570SrM interfaceC738570SrM = this.LIZ.l;
                if (interfaceC738570SrM != null) {
                    interfaceC738570SrM.LIZ(true);
                }
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onFailure(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                C738590SrO c738590SrO = C738590SrO.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("request subtitle - requestUploadAuthKey failed | ");
                sb.append(t2.getMessage());
                c738590SrO.LJ(StringBuilderCache.release(sb));
                InfiniSubtitleWorkerComponent infiniSubtitleWorkerComponent = this.LIZ;
                if (infiniSubtitleWorkerComponent.g > 0) {
                    infiniSubtitleWorkerComponent.x0(z);
                    InfiniSubtitleWorkerComponent infiniSubtitleWorkerComponent2 = this.LIZ;
                    infiniSubtitleWorkerComponent2.g--;
                } else {
                    InterfaceC738570SrM interfaceC738570SrM = infiniSubtitleWorkerComponent.l;
                    if (interfaceC738570SrM != null) {
                        interfaceC738570SrM.LIZ(false);
                    }
                    this.LIZ.g = 2;
                }
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public final void z0(final boolean z) {
        this.k.clear();
        C1894850zIe c1894850zIe = new C1894850zIe();
        this.h = c1894850zIe;
        final Task taskContinueWith = Task.callInBackground(new ACallableS404S0100000_17(this, 13)).continueWith(new AContinuationS29S0210000_17(c1894850zIe.LIZ(), this, z, 1));
        C738590SrO.LIZJ.LJIIJ("request subtitle - timeout(240000) runnable");
        this.f13525m = true;
        this.i.postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.work.InfiniSubtitleWorkerComponent$requestSubtitleAfterGetAuthKey$1
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                Boolean bool;
                String str;
                C692300Qyv c692300QyvY6;
                this.a.f13525m = false;
                Task<Unit> task = taskContinueWith;
                if (task == null || !task.isCompleted() || this.a.k.isEmpty()) {
                    if (TextUtils.isEmpty(SubtitleExtentionsKt.LIZ)) {
                        InterfaceC738570SrM interfaceC738570SrM = this.a.l;
                        if (interfaceC738570SrM != null) {
                            interfaceC738570SrM.LIZLLL(new AnonymousClass1(this.a));
                        }
                    } else {
                        this.a.B0(SubtitleExtentionsKt.LIZ, z);
                    }
                    CreationData creationData = this.a.getCreationData();
                    int iD0 = this.a.D0();
                    Integer numValueOf = Integer.valueOf(this.a.t0().u0(this.a.t0().A0()));
                    C0SPH c0sphS0 = this.a.s0();
                    if (c0sphS0 != null && (c692300QyvY6 = c0sphS0.Y6()) != null) {
                        bool = (Boolean) c692300QyvY6.getValue();
                    } else {
                        bool = null;
                    }
                    if (C759160TjT.LIZLLL(bool)) {
                        str = "clip_edit_page";
                    } else {
                        str = null;
                    }
                    InfiniSubtitleMobKt.LIZLLL(null, "exceed", "", creationData, iD0, "", numValueOf, str);
                    InfiniSubtitleMobKt.LJJIJIIJIL(this.a.getCreationData(), false, null, z, null);
                }
            }

            /* renamed from: com.ss.android.ugc.aweme.tools.infini.subtitle.work.InfiniSubtitleWorkerComponent$requestSubtitleAfterGetAuthKey$1$1, reason: invalid class name */
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
                public AnonymousClass1(Object obj) {
                    super(1, obj, InfiniSubtitleWorkerComponent.class, "requestSubtitleAfterGetAuthKey", "requestSubtitleAfterGetAuthKey(Z)V", 0);
                }

                public final void invoke(boolean z) {
                    ((InfiniSubtitleWorkerComponent) this.receiver).z0(z);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }
            }
        }, 240000L);
    }

    public InfiniSubtitleWorkerComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.e = C680170QfM.LIZ(diContainer, InfiniSubtitleDataComponent.class);
        this.f = C680170QfM.LIZ(diContainer, C0SPH.class);
        this.g = 2;
        this.h = new C1894850zIe();
        Looper looperMyLooper = Looper.myLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper == null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() : looperMyLooper);
        QmiHandler.setName2(transmitHandler, "InfiniSubtitleWorkerComponent_<init>_mSafeHandler");
        this.i = transmitHandler;
        this.k = new ArrayList<>();
    }

    public final void u0(final boolean z) {
        String lrcUrl;
        AVMusic music = getCreationData().getEditorData().getAudioData().getMusic();
        if (music != null && (lrcUrl = music.getLrcUrl()) != null && lrcUrl.length() != 0 && !getCreationData().getEditorData().getAudioData().getMusicModel().getEnableMusicLoop()) {
            AVMusic music2 = getCreationData().getEditorData().getAudioData().getMusic();
            C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
            Intrinsics.checkNotNull(music2);
            String lrcUrl2 = music2.getLrcUrl();
            Intrinsics.checkNotNullExpressionValue(lrcUrl2, "getLrcUrl(...)");
            c1aohLJLJLLL.LJJJJ(lrcUrl2, music2.getLrcType(), new C1AOI() { // from class: X.0SrG
                @Override // X.C1AOI
                public final void LIZ(int i, JSONArray jSONArray) {
                    if (jSONArray != null) {
                        if (!jSONArray.isNull(0)) {
                            InfiniSubtitleWorkerComponent infiniSubtitleWorkerComponent = this.LIZ;
                            infiniSubtitleWorkerComponent.getClass();
                            ArrayList arrayList = new ArrayList();
                            int musicStartTime = infiniSubtitleWorkerComponent.getCreationData().getEditorData().getAudioData().getMusicStartTime();
                            int iD0 = infiniSubtitleWorkerComponent.D0() + musicStartTime;
                            int length = jSONArray.length();
                            for (int i2 = 0; i2 < length; i2++) {
                                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i2);
                                String string = JSONObjectProtectorUtils.getString(jSONObject, "timeId");
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                float f = 1000;
                                int i3 = (int) (Float.parseFloat(string) * f);
                                if (i3 >= iD0) {
                                    break;
                                }
                                UtteranceWithWords utteranceWithWords = new UtteranceWithWords(0, 0, "", new ArrayList(), 0, 0, new ArrayList(), "", UUID.randomUUID().toString());
                                utteranceWithWords.setStartTime(Math.abs(i3 - musicStartTime));
                                String string2 = JSONObjectProtectorUtils.getString(jSONObject, "text");
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                utteranceWithWords.setText(string2);
                                if (i2 == jSONArray.length() - 1) {
                                    utteranceWithWords.setEndTime(iD0 - musicStartTime);
                                } else {
                                    String string3 = JSONObjectProtectorUtils.getString(JSONArrayProtectorUtils.getJSONObject(jSONArray, i2 + 1), "timeId");
                                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                    utteranceWithWords.setEndTime((int) (((Float.parseFloat(string3) * f) - musicStartTime) - 300));
                                }
                                arrayList.add(utteranceWithWords);
                            }
                            if (arrayList.isEmpty()) {
                                this.LIZ.x0(z);
                                return;
                            }
                            InterfaceC738570SrM interfaceC738570SrM = this.LIZ.l;
                            if (interfaceC738570SrM != null) {
                                interfaceC738570SrM.LIZJ(arrayList);
                                return;
                            }
                            return;
                        }
                    }
                    this.LIZ.x0(z);
                }
            });
            return;
        }
        x0(z);
    }

    public final void B0(String str, boolean z) {
        InterfaceC738570SrM interfaceC738570SrM = this.l;
        if (interfaceC738570SrM != null) {
            interfaceC738570SrM.LIZLLL(new ALambdaS15S1110000_17(str, this, z, 12));
        }
    }

    public final void A0(String taskId, boolean z) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        SubtitleMobExtKt.LJ++;
        C738590SrO c738590SrO = C738590SrO.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request subtitle - query submit start | task_id=");
        sb.append(taskId);
        sb.append(" | mandarin=");
        sb.append(z);
        sb.append(" | ");
        sb.append(SubtitleMobExtKt.LJ);
        c738590SrO.LJIIJ(StringBuilderCache.release(sb));
        Task.callInBackground(new ACallableS1S1010000_17(taskId, z, 1)).continueWith(new AContinuationS0S1110100_17(System.currentTimeMillis(), this, taskId, z, 1), Task.UI_THREAD_EXECUTOR, this.h.LIZ());
    }
}
