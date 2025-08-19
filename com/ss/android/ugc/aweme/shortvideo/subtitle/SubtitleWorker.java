package com.ss.android.ugc.aweme.shortvideo.subtitle;

import X.C0S1H;
import X.C1894850zIe;
import X.C1AOH;
import X.C1AOI;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680170QfM;
import X.C701690RXo;
import X.InterfaceC680210QfQ;
import X.InterfaceC716160RwJ;
import X.InterfaceC716520Rwt;
import X.InterfaceC738570SrM;
import Y.ACallableS1S1010000_17;
import Y.ACallableS404S0100000_17;
import Y.AContinuationS0S1110100_17;
import Y.AContinuationS29S0210000_17;
import android.os.Looper;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.UploaderService;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleWorker;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.subtitle.EditSubtitleViewModel$genSubtitleCallBack$1;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEUtils;
import dmt.av.video.VEPreviewMusicParams;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS15S1110000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class SubtitleWorker implements InterfaceC716160RwJ, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer a;
    public int b;
    public int c;
    public C1894850zIe d;
    public final C680150QfK e;
    public String f;
    public final C680150QfK g;
    public final Lazy h;
    public VEEditor i;
    public boolean j;
    public final TransmitHandler k;
    public InterfaceC738570SrM l;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList<UtteranceWithWords> f12555m;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final VideoPublishEditModel LJ() {
        return (VideoPublishEditModel) this.e.getValue(this, n[0]);
    }

    public final C0S1H LJFF() {
        return (C0S1H) this.h.getValue();
    }

    @Override // X.InterfaceC716160RwJ
    public final void cancel() {
        this.d.cancel();
        VEEditor vEEditor = this.i;
        if (vEEditor != null) {
            vEEditor.destroy();
        }
        this.i = null;
    }

    public final boolean LJI() {
        if (!TextUtils.isEmpty(LJ().getMusicPath()) && VEUtils.checkAudioFile(LJ().getMusicPath()) == 0) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SubtitleWorker.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SubtitleWorker.class, "mEditPreviewApi", "getMEditPreviewApi()Lcom/ss/android/ugc/aweme/shortvideo/preview/EditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void LIZLLL(EditSubtitleViewModel$genSubtitleCallBack$1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.l = callback;
    }

    @Override // X.InterfaceC716160RwJ
    public final void LIZ(final boolean z) {
        this.f12555m.clear();
        C1894850zIe c1894850zIe = new C1894850zIe();
        this.d = c1894850zIe;
        final Task taskContinueWith = Task.callInBackground(new ACallableS404S0100000_17(this, 6)).continueWith(new AContinuationS29S0210000_17(c1894850zIe.LIZ(), this, z, 0));
        this.k.postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleWorker$requestSubtitleAfterGetAuthKey$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Task<Unit> task = taskContinueWith;
                if (task == null || !task.isCompleted() || this.f12555m.isEmpty()) {
                    if (TextUtils.isEmpty(SubtitleExtentionsKt.LIZ)) {
                        InterfaceC738570SrM interfaceC738570SrM = this.l;
                        if (interfaceC738570SrM != null) {
                            interfaceC738570SrM.LIZLLL(new AnonymousClass1(this));
                        }
                    } else {
                        this.LJIIIIZZ(SubtitleExtentionsKt.LIZ, z);
                    }
                    SubtitleMobExtKt.LIZIZ(null, "overtime", "", this.LJ(), this.c, "");
                    SubtitleMobExtKt.LIZLLL(this.LJ(), false, null, z, null);
                }
            }

            /* renamed from: com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleWorker$requestSubtitleAfterGetAuthKey$1$1, reason: invalid class name */
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
                public AnonymousClass1(Object obj) {
                    super(1, obj, SubtitleWorker.class, "requestSubtitleAfterGetAuthKey", "requestSubtitleAfterGetAuthKey(Z)V", 0);
                }

                public final void invoke(boolean z) {
                    ((SubtitleWorker) this.receiver).LIZ(z);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }
            }
        }, 60000L);
    }

    public final void LJII(final boolean z) {
        int duration;
        C0S1H c0s1hLJFF = LJFF();
        if (c0s1hLJFF != null) {
            duration = c0s1hLJFF.getDuration();
        } else {
            duration = 0;
        }
        this.c = duration;
        this.f = null;
        this.f12555m.clear();
        Futures.addCallback(new UploaderService(0).LIZLLL(null), new FutureCallback<Object>() { // from class: X.0Sr8
            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onSuccess(Object obj) {
                this.LIZ.LIZ(z);
                InterfaceC738570SrM interfaceC738570SrM = this.LIZ.l;
                if (interfaceC738570SrM != null) {
                    interfaceC738570SrM.LIZ(true);
                }
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onFailure(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                SubtitleWorker subtitleWorker = this.LIZ;
                if (subtitleWorker.b > 0) {
                    subtitleWorker.LJII(z);
                    SubtitleWorker subtitleWorker2 = this.LIZ;
                    subtitleWorker2.b--;
                } else {
                    InterfaceC738570SrM interfaceC738570SrM = subtitleWorker.l;
                    if (interfaceC738570SrM != null) {
                        interfaceC738570SrM.LIZ(false);
                    }
                    this.LIZ.b = 2;
                }
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public SubtitleWorker(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = 2;
        this.d = new C1894850zIe();
        this.e = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC716520Rwt.class);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 207));
        Looper looperMyLooper = Looper.myLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper == null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() : looperMyLooper);
        QmiHandler.setName2(transmitHandler, "SubtitleWorker_<init>_mSafeHandler");
        this.k = transmitHandler;
        this.f12555m = new ArrayList<>();
    }

    @Override // X.InterfaceC716160RwJ
    public final void LIZIZ(final boolean z) {
        String lrcUrl;
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (aVMusic != null) {
            lrcUrl = aVMusic.getLrcUrl();
        } else {
            lrcUrl = null;
        }
        if (loaderUtil.isNotNullOrEmpty(lrcUrl) && !LJ().getEditMusicModel().getEnableMusicLoop() && !LJ().getAdvanceEditorModel().isAdvancedEdit()) {
            AVMusic aVMusic2 = C701690RXo.LJ().LIZ;
            C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
            Intrinsics.checkNotNull(aVMusic2);
            String lrcUrl2 = aVMusic2.getLrcUrl();
            Intrinsics.checkNotNullExpressionValue(lrcUrl2, "getLrcUrl(...)");
            c1aohLJLJLLL.LJJJJ(lrcUrl2, aVMusic2.getLrcType(), new C1AOI() { // from class: X.0Sqt
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C1AOI
                public final void LIZ(int i, JSONArray jSONArray) {
                    int i2;
                    int duration;
                    if (jSONArray != null) {
                        int i3 = 0;
                        if (!jSONArray.isNull(0)) {
                            SubtitleWorker subtitleWorker = this.LIZ;
                            subtitleWorker.getClass();
                            ArrayList arrayList = new ArrayList();
                            VEPreviewMusicParams vEPreviewMusicParams = (VEPreviewMusicParams) ((InterfaceC716520Rwt) subtitleWorker.g.getValue(subtitleWorker, SubtitleWorker.n[1])).ao().getValue();
                            int i4 = 1000;
                            if (vEPreviewMusicParams != null) {
                                i2 = subtitleWorker.LJ().mMusicStart + ((int) (vEPreviewMusicParams.j * 1000));
                            } else {
                                i2 = 0;
                            }
                            C0S1H c0s1hLJFF = subtitleWorker.LJFF();
                            if (c0s1hLJFF != null) {
                                duration = c0s1hLJFF.getDuration();
                            } else {
                                duration = 0;
                            }
                            int i5 = duration + i2;
                            int length = jSONArray.length();
                            while (i3 < length) {
                                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i3);
                                String string = JSONObjectProtectorUtils.getString(jSONObject, "timeId");
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                float f = i4;
                                int i6 = (int) (Float.parseFloat(string) * f);
                                if (i6 >= i2) {
                                    if (i6 >= i5) {
                                        break;
                                    }
                                    UtteranceWithWords utteranceWithWords = new UtteranceWithWords(0, 0, "", new ArrayList(), 0, 0, new ArrayList(), "", UUID.randomUUID().toString());
                                    utteranceWithWords.setStartTime(Math.abs(i6 - i2));
                                    String string2 = JSONObjectProtectorUtils.getString(jSONObject, "text");
                                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                    utteranceWithWords.setText(string2);
                                    if (i3 == jSONArray.length() - 1) {
                                        utteranceWithWords.setEndTime(i5 - i2);
                                    } else {
                                        String string3 = JSONObjectProtectorUtils.getString(JSONArrayProtectorUtils.getJSONObject(jSONArray, i3 + 1), "timeId");
                                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                        utteranceWithWords.setEndTime((int) (((Float.parseFloat(string3) * f) - i2) - 300));
                                    }
                                    arrayList.add(utteranceWithWords);
                                }
                                i3++;
                                i4 = 1000;
                            }
                            if (arrayList.isEmpty()) {
                                this.LIZ.LJII(z);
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
                    this.LIZ.LJII(z);
                }
            });
            return;
        }
        LJII(z);
    }

    public final void LJIIIIZZ(String str, boolean z) {
        InterfaceC738570SrM interfaceC738570SrM = this.l;
        if (interfaceC738570SrM != null) {
            interfaceC738570SrM.LIZLLL(new ALambdaS15S1110000_17(str, this, z, 5));
        }
    }

    @Override // X.InterfaceC716160RwJ
    public final void LIZJ(String taskId, boolean z) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        SubtitleMobExtKt.LJ++;
        Task.callInBackground(new ACallableS1S1010000_17(taskId, z, 0)).continueWith(new AContinuationS0S1110100_17(System.currentTimeMillis(), this, taskId, z, 0), Task.UI_THREAD_EXECUTOR, this.d.LIZ());
    }
}
