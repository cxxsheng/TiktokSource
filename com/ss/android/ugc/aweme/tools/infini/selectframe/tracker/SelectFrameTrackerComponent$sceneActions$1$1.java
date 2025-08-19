package com.ss.android.ugc.aweme.tools.infini.selectframe.tracker;

import X.C0LYG;
import X.C0MCY;
import X.C2274291DtI;
import X.C680150QfK;
import X.InterfaceC1760420vnp;
import X.InterfaceC766750Tvi;
import android.app.Activity;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.selectframe.SelectFrameEditData;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* loaded from: classes11.dex */
public /* synthetic */ class SelectFrameTrackerComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public SelectFrameTrackerComponent$sceneActions$1$1(Object obj) {
        super(0, obj, SelectFrameTrackerComponent.class, "onConfirmClick", "onConfirmClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() throws JSONException {
        NLETrack nLETrackLJJJLL;
        NLETrackSlot nLETrackSlot;
        SelectFrameTrackerComponent selectFrameTrackerComponent = (SelectFrameTrackerComponent) this.receiver;
        if (!selectFrameTrackerComponent.getState().LIZ) {
            selectFrameTrackerComponent.setState(AFLambdaS375S0000000_18.get$arr$(273));
            CreativeMonitorExperiment.LJII("click_select_frame_option", new ALambdaS902S0100000_18(selectFrameTrackerComponent, 755));
            if (selectFrameTrackerComponent.getState().LIZJ) {
                C680150QfK c680150QfK = selectFrameTrackerComponent.c;
                KProperty<?>[] kPropertyArr = SelectFrameTrackerComponent.f;
                NLEMediaSessionPublic nLEMediaSessionPublicC41 = ((InterfaceC766750Tvi) c680150QfK.getValue(selectFrameTrackerComponent, kPropertyArr[1])).C41();
                if (nLEMediaSessionPublicC41 != null) {
                    final CreationData creationData = ((SelectFrameEditData) selectFrameTrackerComponent.d.getValue(selectFrameTrackerComponent, kPropertyArr[2])).getCreationData();
                    final long j = selectFrameTrackerComponent.getState().LIZIZ;
                    Activity context = C2274291DtI.LJ(selectFrameTrackerComponent);
                    final SelectFrameTrackerComponent$onConfirmClick$3 selectFrameTrackerComponent$onConfirmClick$3 = new SelectFrameTrackerComponent$onConfirmClick$3(selectFrameTrackerComponent);
                    final AFLambdaS316S0000000_18 onFailed = AFLambdaS316S0000000_18.get$arr$(660);
                    Intrinsics.checkNotNullParameter(creationData, "creationData");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(onFailed, "onFailed");
                    NLEModel nLEModel = nLEMediaSessionPublicC41.LJ;
                    if (nLEModel != null && (nLETrackLJJJLL = nLEModel.LJJJLL()) != null && (nLETrackSlot = nLETrackLJJJLL.LJJLIIIJLLLLLLLZ().get(0)) != null) {
                        String strLJ = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL()).getResource().LJ();
                        C0MCY c0mcy = C0MCY.LIZ;
                        Intrinsics.checkNotNull(strLJ);
                        C0LYG c0lygLIZLLL = c0mcy.LIZLLL(context, strLJ);
                        nLETrackSlot.LJJLIIIJILLIZJL().getType().name();
                        VEUtils.getVideoFrames2(strLJ, new int[]{(int) j}, c0lygLIZLLL.LIZIZ, c0lygLIZLLL.LIZJ, false, new InterfaceC1760420vnp() { // from class: X.0GjU
                            @Override // X.InterfaceC1760420vnp
                            public final boolean processFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
                                if (byteBuffer != null) {
                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(byteBuffer.position(0));
                                    StringBuilder sb = StringBuilderCache.get();
                                    String creationId = creationData.getEditContextModel().getCreationId();
                                    if (creationId == null) {
                                        creationId = C500380Jd3.LIZ();
                                    }
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(C427920GjT.LIZ(C2268221DjV.LIZ().LJLL().LJ(creationId).LIZ));
                                    sb2.append(DraftResourceType.INFINI_PREVIEW.getNameSpace());
                                    String str = File.separator;
                                    sb2.append(str);
                                    sb2.append("select_frame");
                                    sb.append(StringBuilderCache.release(sb2));
                                    sb.append(str);
                                    sb.append("source_");
                                    sb.append(System.currentTimeMillis());
                                    sb.append(".jpg");
                                    String strRelease = StringBuilderCache.release(sb);
                                    if (!FileUtils.LIZJ(strRelease)) {
                                        FileUtils.LJII(strRelease, true);
                                    }
                                    C540660L2f.LJII(100, Bitmap.CompressFormat.JPEG, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new File(strRelease));
                                    selectFrameTrackerComponent$onConfirmClick$3.invoke(strRelease, Integer.valueOf(i), Integer.valueOf(i2), Long.valueOf(j));
                                    return true;
                                }
                                onFailed.invoke();
                                return false;
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
            C2274291DtI.LJ(selectFrameTrackerComponent).finish();
        }
    }
}
