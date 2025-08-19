package com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next;

import X.C0R66;
import X.C1G59;
import X.C2268221DjV;
import X.C433190Gry;
import X.C542850LAq;
import X.InterfaceC1098730eaa;
import X.InterfaceC1098740eab;
import android.os.Bundle;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.vealgorithm.VEAlgorithm;
import com.ss.android.ttve.vealgorithm.params.VEFaceReenactParam;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.mvtheme.MvNetFileBean;
import com.ss.android.ugc.aweme.mvtheme.MvSourceItemInfo;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.cutsamemv.imuse.TemplateMonitor;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.base.BaseMvMediaGoNextImpl;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEMVAlgorithmConfig;
import com.ss.android.vesdk.VEUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class MvMediaClientAlgorithmNextImpl extends BaseMvMediaGoNextImpl implements ByteXGenericLifecycleObserver {
    public final ShortVideoContext l;

    /* renamed from: m, reason: collision with root package name */
    public VEAlgorithm f13619m;
    public String n;
    public long o;
    public boolean p;
    public boolean q;
    public boolean r;

    static {
        new Companion(0);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // X.InterfaceC708140RjN
    public final void LIZIZ() {
        VEAlgorithm vEAlgorithm = this.f13619m;
        if (vEAlgorithm != null) {
            this.r = true;
            vEAlgorithm.cancel();
            vEAlgorithm.destroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        VEAlgorithm vEAlgorithm = this.f13619m;
        if (vEAlgorithm != null) {
            if (!this.p) {
                this.r = true;
                vEAlgorithm.cancel();
            }
            vEAlgorithm.destroy();
        }
        this.j.dismiss();
        C1G59.LIZLLL(C433190Gry.LIZIZ, "MV_LocalAlgorithm", "on pause");
    }

    @Override // com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.base.BaseMvMediaGoNextImpl, X.InterfaceC708140RjN
    public final void LIZ(final MvCreateVideoData videoData) {
        Intrinsics.checkNotNullParameter(videoData, "videoData");
        super.LIZ(videoData);
        this.q = false;
        this.r = false;
        this.f13619m = new VEAlgorithm();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C2268221DjV.LIZ().LJJIJL().LIZIZ(this.l.F, DraftResourceType.MV_THEME));
        sb.append(C542850LAq.LJII(".mp4"));
        this.n = StringBuilderCache.release(sb);
        final VEAlgorithm vEAlgorithm = this.f13619m;
        if (vEAlgorithm != null) {
            String strLIZ = this.b.LIZ();
            Intrinsics.checkNotNull(strLIZ);
            VEMVAlgorithmConfig mVAlgorithmConfigs = VEUtils.getMVAlgorithmConfigs(strLIZ, videoData.srcSelectMediaList);
            Intrinsics.checkNotNull(mVAlgorithmConfigs);
            VEMVAlgorithmConfig.AlgorithmInfo[] algorithmInfoArr = mVAlgorithmConfigs.infos;
            if (algorithmInfoArr.length == 1) {
                VEMVAlgorithmConfig.AlgorithmInfo.AlgorithmItem[] algorithmItemArr = algorithmInfoArr[0].items;
                if (algorithmItemArr.length == 1 && Intrinsics.areEqual(algorithmItemArr[0].algorithmName, "image_animation")) {
                    String algorithmParamJson = mVAlgorithmConfigs.infos[0].items[0].algorithmParamJson;
                    Intrinsics.checkNotNullExpressionValue(algorithmParamJson, "algorithmParamJson");
                    try {
                        JSONObject jSONObject = new JSONObject(algorithmParamJson);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(this.b.LIZ());
                        sb2.append('/');
                        sb2.append(jSONObject.optString("key_point_file_path"));
                        String strRelease = StringBuilderCache.release(sb2);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(this.b.LIZ());
                        sb3.append('/');
                        sb3.append(jSONObject.optString("config_file_path"));
                        String strRelease2 = StringBuilderCache.release(sb3);
                        boolean zOptBoolean = jSONObject.optBoolean("need_blend");
                        String strLJII = C2268221DjV.LIZ().LIZ().getFileProvider().LJII(DraftResourceType.GAN_MV.getNameSpace());
                        final VEFaceReenactParam vEFaceReenactParam = new VEFaceReenactParam();
                        vEFaceReenactParam.imagePath = videoData.srcSelectMediaList.get(0);
                        vEFaceReenactParam.keyPointFilePath = strRelease;
                        vEFaceReenactParam.algConfigJson = strRelease2;
                        vEFaceReenactParam.blend = zOptBoolean;
                        vEFaceReenactParam.hwEncode = true;
                        vEFaceReenactParam.outputPath = this.n;
                        vEFaceReenactParam.kernel_path = strLJII;
                        vEFaceReenactParam.outMaxWidth = C2268221DjV.LIZ().LJIJJ().getVideoWidth();
                        vEFaceReenactParam.outMaxHeight = C2268221DjV.LIZ().LJIJJ().getVideoHeight();
                        TransmitHandler transmitHandler = new TransmitHandler() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.MvMediaClientAlgorithmNextImpl$faceReenact$mSWHandler$1
                            @Override // android.os.Handler
                            public final void handleMessage(Message msg) {
                                try {
                                    StackCarrier.replay(msg);
                                    Intrinsics.checkNotNullParameter(msg, "msg");
                                    if (msg.what == 1000) {
                                        VEAlgorithm vEAlgorithm2 = vEAlgorithm;
                                        MvMediaClientAlgorithmNextImpl mvMediaClientAlgorithmNextImpl = this;
                                        VEFaceReenactParam vEFaceReenactParam2 = vEFaceReenactParam;
                                        mvMediaClientAlgorithmNextImpl.r = false;
                                        vEAlgorithm2.cancel();
                                        vEAlgorithm2.destroy();
                                        vEFaceReenactParam2.hwEncode = false;
                                        vEAlgorithm2.init(vEFaceReenactParam2);
                                        vEAlgorithm2.start();
                                    }
                                } finally {
                                    StackCarrier.restore();
                                }
                            }
                        };
                        QmiHandler.setName2(transmitHandler, "MvMediaClientAlgorithmNextImpl_faceReenact_mSWHandler");
                        final MvMediaClientAlgorithmNextImpl$faceReenact$mSWHandler$1 mvMediaClientAlgorithmNextImpl$faceReenact$mSWHandler$1 = (MvMediaClientAlgorithmNextImpl$faceReenact$mSWHandler$1) transmitHandler;
                        InterfaceC1098730eaa interfaceC1098730eaa = new InterfaceC1098730eaa() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.MvMediaClientAlgorithmNextImpl$faceReenact$pListener$1
                            @Override // X.InterfaceC1098730eaa
                            public final void LIZ(float f, boolean z) {
                                if (f >= 1.0f || z) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append(C2268221DjV.LIZ().LJJIJL().LIZIZ(this.LIZ.l.F, DraftResourceType.MV_THEME));
                                    sb4.append(C542850LAq.LJII(".png"));
                                    String strRelease3 = StringBuilderCache.release(sb4);
                                    FileUtils.LJFF(videoData.srcSelectMediaList.get(0), strRelease3);
                                    MvCreateVideoData mvCreateVideoData = videoData;
                                    MvMediaClientAlgorithmNextImpl mvMediaClientAlgorithmNextImpl = this.LIZ;
                                    mvCreateVideoData.selectMediaList.clear();
                                    mvCreateVideoData.selectMediaList.add(strRelease3);
                                    mvCreateVideoData.localAlgorithmMaterials.clear();
                                    mvCreateVideoData.localAlgorithmMaterials.add(mvMediaClientAlgorithmNextImpl.n);
                                    mvCreateVideoData.newMaskFileData.clear();
                                    ArrayList<MvNetFileBean> arrayList = mvCreateVideoData.newMaskFileData;
                                    String str = mvMediaClientAlgorithmNextImpl.n;
                                    Intrinsics.checkNotNull(str);
                                    arrayList.add(new MvNetFileBean(strRelease3, "image_animation", str, ""));
                                    TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                    QmiHandler.setName2(transmitHandler2, "MvMediaClientAlgorithmNextImpl$faceReenact$pListener$1_onProcess");
                                    final MvMediaClientAlgorithmNextImpl mvMediaClientAlgorithmNextImpl2 = this.LIZ;
                                    final MvCreateVideoData mvCreateVideoData2 = videoData;
                                    transmitHandler2.post(new Runnable() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.MvMediaClientAlgorithmNextImpl$faceReenact$pListener$1$onProcess$2
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            long jCurrentTimeMillis = System.currentTimeMillis() - mvMediaClientAlgorithmNextImpl2.o;
                                            C433190Gry c433190Gry = C433190Gry.LIZIZ;
                                            StringBuilder sb5 = StringBuilderCache.get();
                                            sb5.append("success, duration = ");
                                            sb5.append(jCurrentTimeMillis);
                                            sb5.append(", outputPath = ");
                                            sb5.append(mvMediaClientAlgorithmNextImpl2.n);
                                            C1G59.LIZLLL(c433190Gry, "MV_VEFaceReenactParam", StringBuilderCache.release(sb5));
                                            MvMediaClientAlgorithmNextImpl mvMediaClientAlgorithmNextImpl3 = mvMediaClientAlgorithmNextImpl2;
                                            mvMediaClientAlgorithmNextImpl3.p = true;
                                            mvMediaClientAlgorithmNextImpl3.j.dismiss();
                                            MvMediaClientAlgorithmNextImpl mvMediaClientAlgorithmNextImpl4 = mvMediaClientAlgorithmNextImpl2;
                                            MvCreateVideoData mvCreateVideoData3 = mvCreateVideoData2;
                                            ArrayList<MvSourceItemInfo> sourceItemList = mvCreateVideoData3.sourceItemList;
                                            Intrinsics.checkNotNullExpressionValue(sourceItemList, "sourceItemList");
                                            mvMediaClientAlgorithmNextImpl4.LIZJ(mvCreateVideoData3, sourceItemList);
                                            TemplateMonitor.LJIIJ("image_animation", mvCreateVideoData2.mvId, System.currentTimeMillis() - mvMediaClientAlgorithmNextImpl2.g, "", mvCreateVideoData2.srcSelectMediaList.size(), true, 0, "");
                                        }
                                    });
                                }
                            }
                        };
                        InterfaceC1098740eab interfaceC1098740eab = new InterfaceC1098740eab() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.MvMediaClientAlgorithmNextImpl$faceReenact$eListener$1
                            @Override // X.InterfaceC1098740eab
                            public final void onError(final int i, final String str) {
                                C433190Gry c433190Gry = C433190Gry.LIZIZ;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("mFirstErrorOccurred is ");
                                sb4.append(this.LIZ.q);
                                sb4.append(", mCancelledByUser is ");
                                sb4.append(this.LIZ.r);
                                C1G59.LIZLLL(c433190Gry, "faceReenactFlagTest", StringBuilderCache.release(sb4));
                                MvMediaClientAlgorithmNextImpl mvMediaClientAlgorithmNextImpl = this.LIZ;
                                if (!mvMediaClientAlgorithmNextImpl.q) {
                                    if (!mvMediaClientAlgorithmNextImpl.r) {
                                        C1G59.LIZLLL(c433190Gry, "MV_VEFaceReenactParam", "start SWEncode");
                                        Message messageObtain = Message.obtain();
                                        messageObtain.what = 1000;
                                        sendMessage(messageObtain);
                                    } else {
                                        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                        QmiHandler.setName2(transmitHandler2, "MvMediaClientAlgorithmNextImpl$faceReenact$eListener$1_onError");
                                        final MvMediaClientAlgorithmNextImpl mvMediaClientAlgorithmNextImpl2 = this.LIZ;
                                        final MvCreateVideoData mvCreateVideoData = videoData;
                                        transmitHandler2.post(new Runnable() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.MvMediaClientAlgorithmNextImpl$faceReenact$eListener$1$onError$1
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                long jCurrentTimeMillis = System.currentTimeMillis() - mvMediaClientAlgorithmNextImpl2.o;
                                                C433190Gry c433190Gry2 = C433190Gry.LIZIZ;
                                                StringBuilder sb5 = StringBuilderCache.get();
                                                sb5.append("failed with errCode: ");
                                                sb5.append(i);
                                                sb5.append(", errMsg: ");
                                                sb5.append(str);
                                                sb5.append(", duration = ");
                                                sb5.append(jCurrentTimeMillis);
                                                C1G59.LIZLLL(c433190Gry2, "MV_VEFaceReenactParam", StringBuilderCache.release(sb5));
                                                FragmentActivity fragmentActivity = mvMediaClientAlgorithmNextImpl2.a;
                                                CreativeStyleToastFactory.LIZJ(fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f114db4));
                                                long jCurrentTimeMillis2 = System.currentTimeMillis() - mvMediaClientAlgorithmNextImpl2.g;
                                                int size = mvCreateVideoData.srcSelectMediaList.size();
                                                TemplateMonitor.LJIIJ("image_animation", mvCreateVideoData.mvId, jCurrentTimeMillis2, str, size, false, Integer.valueOf(i), "");
                                                mvMediaClientAlgorithmNextImpl2.j.dismiss();
                                            }
                                        });
                                    }
                                    this.LIZ.q = true;
                                    return;
                                }
                                if (!mvMediaClientAlgorithmNextImpl.r) {
                                    return;
                                }
                                TransmitHandler transmitHandler3 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                QmiHandler.setName2(transmitHandler3, "MvMediaClientAlgorithmNextImpl$faceReenact$eListener$1_onError");
                                final MvMediaClientAlgorithmNextImpl mvMediaClientAlgorithmNextImpl3 = this.LIZ;
                                final MvCreateVideoData mvCreateVideoData2 = videoData;
                                transmitHandler3.post(new Runnable() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.MvMediaClientAlgorithmNextImpl$faceReenact$eListener$1$onError$2
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        long jCurrentTimeMillis = System.currentTimeMillis() - mvMediaClientAlgorithmNextImpl3.o;
                                        C433190Gry c433190Gry2 = C433190Gry.LIZIZ;
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("failed with errCode: ");
                                        sb5.append(i);
                                        sb5.append(", errMsg: ");
                                        sb5.append(str);
                                        sb5.append(", duration = ");
                                        sb5.append(jCurrentTimeMillis);
                                        C1G59.LIZLLL(c433190Gry2, "MV_VEFaceReenactParam", StringBuilderCache.release(sb5));
                                        FragmentActivity fragmentActivity = mvMediaClientAlgorithmNextImpl3.a;
                                        CreativeStyleToastFactory.LIZJ(fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f114db4));
                                        long jCurrentTimeMillis2 = System.currentTimeMillis() - mvMediaClientAlgorithmNextImpl3.g;
                                        int size = mvCreateVideoData2.srcSelectMediaList.size();
                                        TemplateMonitor.LJIIJ("image_animation", mvCreateVideoData2.mvId, jCurrentTimeMillis2, str, size, false, Integer.valueOf(i), "");
                                        mvMediaClientAlgorithmNextImpl3.j.dismiss();
                                    }
                                });
                            }
                        };
                        vEAlgorithm.init(vEFaceReenactParam);
                        vEAlgorithm.setProcessListener(interfaceC1098730eaa);
                        vEAlgorithm.setErrorListener(interfaceC1098740eab);
                        this.o = System.currentTimeMillis();
                        vEAlgorithm.start();
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mv.cho2.nex.mvm1", "facree2", "org/json/JSONException", ProfileManager.VERSION);
                        C1G59.LJIIIIZZ(C433190Gry.LIZIZ, "MV_VEFaceReenactParam", e);
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MvMediaClientAlgorithmNextImpl(Bundle bundle, FragmentActivity activity, ObjectContainer objectContainer, ShortVideoContext shortVideoContext, MvThemeData selectMvData, List list) {
        super(bundle, activity, shortVideoContext, selectMvData, list);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(selectMvData, "selectMvData");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.l = shortVideoContext;
        if (objectContainer == null) {
            activity.getLifecycle().addObserver(this);
        } else {
            C0R66.LJIIIIZZ(objectContainer, activity).getLifecycle().addObserver(this);
        }
    }
}
