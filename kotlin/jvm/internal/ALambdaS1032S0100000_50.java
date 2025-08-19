package kotlin.jvm.internal;

import X.C0MD7;
import X.C0MD9;
import X.C1DWT;
import X.C1FD1;
import X.C1G0M;
import X.C2300961EvD;
import X.C2307301FCz;
import X.C2312121FVn;
import X.C2312131FVo;
import X.C956320ast;
import X.InterfaceC568420MAz;
import android.content.Intent;
import android.os.Message;
import com.bytedance.android.livesdk.dsl.util.DSLLog;
import com.bytedance.android.livesdk.dslservice.util.DSLTemplateCenter;
import com.bytedance.android.livesdkapi.depend.model.live.LiveDSLModel;
import com.bytedance.android.livesdkapi.depend.model.live.room.dsl.BackendDslInfo;
import com.bytedance.android.livesdkapi.depend.model.live.room.dsl.BackendDsls;
import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectionListView;
import com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaSelectListView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.impl.handler.subscribe.CheckSubscribeFeedApiHandler;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.privacy.publish.AwemePermissionMonitor;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.types.DiyPropUploadVideoHandler;
import com.ss.android.ugc.aweme.sticker.types.DiyPropUploadVideoHandler$goToCut$1$2$1;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.BackgroundVideoStickerPresenter;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.BackgroundVideoStickerPresenter$goToCut$1$1$1;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.UploadPicStickerScanManager;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.data.UploadPicData;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class ALambdaS1032S0100000_50 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1032S0100000_50(BaseMediaSelectListView baseMediaSelectListView, BaseMediaSelectListView<Object> baseMediaSelectListView2) {
        super(3);
        this.$t = baseMediaSelectListView2;
        this.l0 = baseMediaSelectListView;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            case 11:
                return invoke$11(this, obj, obj2, obj3);
            case 12:
                return invoke$12(this, obj, obj2, obj3);
            case 13:
                return invoke$13(this, obj, obj2, obj3);
            case 14:
                return invoke$14(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1032S0100000_50(BaseMaterialSelectionListView baseMaterialSelectionListView, BaseMaterialSelectionListView<DATA> baseMaterialSelectionListView2) {
        super(3);
        this.$t = baseMaterialSelectionListView2;
        this.l0 = baseMaterialSelectionListView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1032S0100000_50(Map map, Map<String, String> map2) {
        super(3);
        this.$t = map2;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1032S0100000_50(DSLTemplateCenter dSLTemplateCenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = dSLTemplateCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1032S0100000_50(C2307301FCz c2307301FCz, int i) {
        super(3);
        this.$t = i;
        this.l0 = c2307301FCz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1032S0100000_50(BackgroundVideoStickerPresenter backgroundVideoStickerPresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = backgroundVideoStickerPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1032S0100000_50(UploadPicStickerScanManager uploadPicStickerScanManager, int i) {
        super(3);
        this.$t = i;
        this.l0 = uploadPicStickerScanManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1032S0100000_50(DiyPropUploadVideoHandler diyPropUploadVideoHandler, int i) {
        super(3);
        this.$t = i;
        this.l0 = diyPropUploadVideoHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1032S0100000_50(CheckSubscribeFeedApiHandler checkSubscribeFeedApiHandler, int i) {
        super(3);
        this.$t = i;
        this.l0 = checkSubscribeFeedApiHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1032S0100000_50 aLambdaS1032S0100000_50, final Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        final MaterialSelectedState state = (MaterialSelectedState) obj3;
        Intrinsics.checkNotNullParameter(state, "state");
        BaseMaterialSelectionListView baseMaterialSelectionListView = (BaseMaterialSelectionListView) aLambdaS1032S0100000_50.l0;
        final int iLJIIIIZZ = baseMaterialSelectionListView.LJIIIIZZ(iIntValue);
        baseMaterialSelectionListView.LJIIL.onNext(new C0MD9<DATA>(obj, iLJIIIIZZ, state) { // from class: X.0MD8
            public final DATA LIZ;
            public final int LIZIZ;
            public final MaterialSelectedState LIZJ;

            public final boolean equals(Object obj4) {
                if (this == obj4) {
                    return true;
                }
                if (!(obj4 instanceof C0MD8)) {
                    return false;
                }
                C0MD8 c0md8 = (C0MD8) obj4;
                return Intrinsics.areEqual(this.LIZ, c0md8.LIZ) && this.LIZIZ == c0md8.LIZIZ && this.LIZJ == c0md8.LIZJ;
            }

            public final int hashCode() {
                DATA data = this.LIZ;
                return ((((data == null ? 0 : data.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode();
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MaterialCanceled(data=");
                sb.append(this.LIZ);
                sb.append(", position=");
                sb.append(this.LIZIZ);
                sb.append(", state=");
                sb.append(this.LIZJ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                Intrinsics.checkNotNullParameter(state, "state");
                this.LIZ = obj;
                this.LIZIZ = iLJIIIIZZ;
                this.LIZJ = state;
            }
        });
        InterfaceC568420MAz<DATA> interfaceC568420MAz = baseMaterialSelectionListView.LJIIJ;
        if (interfaceC568420MAz != 0) {
            interfaceC568420MAz.Ng(obj);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS1032S0100000_50 aLambdaS1032S0100000_50, Object obj, Object obj2, Object obj3) {
        String compressorStack1 = (String) obj;
        String compressorStack2 = (String) obj2;
        String originStack = (String) obj3;
        Intrinsics.checkNotNullParameter(compressorStack1, "compressorStack1");
        Intrinsics.checkNotNullParameter(compressorStack2, "compressorStack2");
        Intrinsics.checkNotNullParameter(originStack, "originStack");
        Map map = (Map) aLambdaS1032S0100000_50.l0;
        map.put("stack_trace_1", compressorStack1);
        map.put("stack_trace_2", compressorStack2);
        AwemePermissionMonitor.LIZJ("story_permission_diff_track", map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS1032S0100000_50 aLambdaS1032S0100000_50, Object obj, Object obj2, Object obj3) {
        ((DiyPropUploadVideoHandler) aLambdaS1032S0100000_50.l0).LJIIJJI(((Number) obj).intValue(), ((Number) obj2).intValue(), (Intent) obj3, new DiyPropUploadVideoHandler$goToCut$1$2$1(((DiyPropUploadVideoHandler) aLambdaS1032S0100000_50.l0).l));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS1032S0100000_50 aLambdaS1032S0100000_50, Object obj, Object obj2, Object obj3) {
        ((BackgroundVideoStickerPresenter) aLambdaS1032S0100000_50.l0).LJIIJ(((Number) obj).intValue(), ((Number) obj2).intValue(), (Intent) obj3, new BackgroundVideoStickerPresenter$goToCut$1$1$1(((BackgroundVideoStickerPresenter) aLambdaS1032S0100000_50.l0).k));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1032S0100000_50 aLambdaS1032S0100000_50, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        MaterialSelectedState state = (MaterialSelectedState) obj3;
        Intrinsics.checkNotNullParameter(state, "state");
        BaseMaterialSelectionListView baseMaterialSelectionListView = (BaseMaterialSelectionListView) aLambdaS1032S0100000_50.l0;
        baseMaterialSelectionListView.LJIIL.onNext(new C0MD7(obj, baseMaterialSelectionListView.LJIIIIZZ(iIntValue), state));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1032S0100000_50 aLambdaS1032S0100000_50, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        MaterialSelectedState state = (MaterialSelectedState) obj3;
        Intrinsics.checkNotNullParameter(state, "state");
        BaseMediaSelectListView baseMediaSelectListView = (BaseMediaSelectListView) aLambdaS1032S0100000_50.l0;
        baseMediaSelectListView.LJIJJ.onNext(new C2312121FVn(obj, baseMediaSelectListView.LJIIIIZZ(iIntValue), state, baseMediaSelectListView.LJIIJ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1032S0100000_50 aLambdaS1032S0100000_50, Object obj, Object obj2, Object obj3) {
        boolean zK31;
        int iIntValue = ((Number) obj2).intValue();
        MaterialSelectedState state = (MaterialSelectedState) obj3;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC568420MAz<DATA> interfaceC568420MAz = ((BaseMediaSelectListView) aLambdaS1032S0100000_50.l0).LJIIJJI;
        if (interfaceC568420MAz != 0) {
            zK31 = interfaceC568420MAz.k31(obj);
        } else {
            zK31 = true;
        }
        if (state.isSelected() || zK31) {
            BaseMediaSelectListView baseMediaSelectListView = (BaseMediaSelectListView) aLambdaS1032S0100000_50.l0;
            baseMediaSelectListView.LJIJJ.onNext(new C2312121FVn(obj, baseMediaSelectListView.LJIIIIZZ(iIntValue), state, baseMediaSelectListView.LJIIJ));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1032S0100000_50 aLambdaS1032S0100000_50, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        MaterialSelectedState state = (MaterialSelectedState) obj3;
        Intrinsics.checkNotNullParameter(state, "state");
        BaseMediaSelectListView baseMediaSelectListView = (BaseMediaSelectListView) aLambdaS1032S0100000_50.l0;
        baseMediaSelectListView.LJIJJ.onNext(new C2312131FVo(obj, baseMediaSelectListView.LJIIIIZZ(iIntValue), state, baseMediaSelectListView.LJIIJ));
        InterfaceC568420MAz<DATA> interfaceC568420MAz = baseMediaSelectListView.LJIIJJI;
        if (interfaceC568420MAz != 0) {
            interfaceC568420MAz.le1(obj, state);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS1032S0100000_50 aLambdaS1032S0100000_50, Object obj, Object obj2, Object obj3) {
        String compressorStack1 = (String) obj;
        String compressorStack2 = (String) obj2;
        String originStack = (String) obj3;
        Intrinsics.checkNotNullParameter(compressorStack1, "compressorStack1");
        Intrinsics.checkNotNullParameter(compressorStack2, "compressorStack2");
        Intrinsics.checkNotNullParameter(originStack, "originStack");
        Map map = (Map) aLambdaS1032S0100000_50.l0;
        map.put("stack_trace_1", compressorStack1);
        map.put("stack_trace_2", compressorStack2);
        AwemePermissionMonitor.LIZJ("story_permission_check_fail_track", map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS1032S0100000_50 aLambdaS1032S0100000_50, Object obj, Object obj2, Object obj3) {
        String compressorStack1 = (String) obj;
        String compressorStack2 = (String) obj2;
        String originStack = (String) obj3;
        Intrinsics.checkNotNullParameter(compressorStack1, "compressorStack1");
        Intrinsics.checkNotNullParameter(compressorStack2, "compressorStack2");
        Intrinsics.checkNotNullParameter(originStack, "originStack");
        Map map = (Map) aLambdaS1032S0100000_50.l0;
        map.put("stack_trace_1", compressorStack1);
        map.put("stack_trace_2", compressorStack2);
        AwemePermissionMonitor.LIZJ("publish_permission_type_downgrade_track", map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS1032S0100000_50 aLambdaS1032S0100000_50, Object obj, Object obj2, Object obj3) {
        String compressorStack1 = (String) obj;
        String compressorStack2 = (String) obj2;
        String originStack = (String) obj3;
        Intrinsics.checkNotNullParameter(compressorStack1, "compressorStack1");
        Intrinsics.checkNotNullParameter(compressorStack2, "compressorStack2");
        Intrinsics.checkNotNullParameter(originStack, "originStack");
        Map map = (Map) aLambdaS1032S0100000_50.l0;
        map.put("stack_trace_1", compressorStack1);
        map.put("stack_trace_2", compressorStack2);
        AwemePermissionMonitor.LIZJ("privacy_illegal_assignment_track", map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1032S0100000_50 aLambdaS1032S0100000_50, Object obj, Object obj2, Object obj3) {
        BackendDsls backendDsls = (BackendDsls) obj;
        DSLTemplateCenter dSLTemplateCenter = (DSLTemplateCenter) aLambdaS1032S0100000_50.l0;
        List<BackendDslInfo> list = null;
        if (backendDsls != null) {
            list = backendDsls.cardList;
        }
        dSLTemplateCenter.getClass();
        DSLLog.LIZ("start consume backend cards");
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (BackendDslInfo backendDslInfo : list) {
                LiveDSLModel liveDSLModel = backendDslInfo.detail;
                if (liveDSLModel != null) {
                    C1G0M c1g0m = new C1G0M();
                    c1g0m.LIZ = C956320ast.LIZIZ(liveDSLModel);
                    String dslData = liveDSLModel.getDslData();
                    String str = "";
                    if (dslData == null) {
                        dslData = "";
                    }
                    c1g0m.LIZIZ = dslData;
                    String str2 = backendDslInfo.position;
                    if (str2 != null) {
                        str = str2;
                    }
                    c1g0m.LIZJ = str;
                    arrayList.add(c1g0m);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                dSLTemplateCenter.LIZLLL((C1G0M) it.next());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS1032S0100000_50 aLambdaS1032S0100000_50, Object obj, Object obj2, Object obj3) {
        Object next;
        String path = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(path, "path");
        if (zBooleanValue) {
            Message messageObtain = Message.obtain();
            UploadPicData uploadPicData = new UploadPicData(path);
            uploadPicData.setValid(true);
            Iterator it = ((ArrayList) ((C2307301FCz) aLambdaS1032S0100000_50.l0).LJIILLIIL).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((MediaModel) next).getFileLocalUriPath(), path)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            MediaModel mediaModel = (MediaModel) next;
            if (mediaModel != null) {
                uploadPicData.setWidth(mediaModel.getWidth());
                uploadPicData.setHeight(mediaModel.getHeight());
            }
            uploadPicData.setStickerId(((C2307301FCz) aLambdaS1032S0100000_50.l0).LJIILJJIL);
            messageObtain.obj = uploadPicData;
            messageObtain.what = 1002;
            C1FD1 c1fd1 = ((C2307301FCz) aLambdaS1032S0100000_50.l0).LJIIL;
            if (c1fd1 != null) {
                c1fd1.sendMessage(messageObtain);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS1032S0100000_50 aLambdaS1032S0100000_50, Object obj, Object obj2, Object obj3) {
        MediaModel next;
        String path = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(path, "path");
        if (zBooleanValue) {
            UploadPicData uploadPicData = new UploadPicData(path);
            uploadPicData.setValid(true);
            Iterator<MediaModel> it = ((UploadPicStickerScanManager) aLambdaS1032S0100000_50.l0).LJIILIIL.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.getFileLocalUriPath(), path)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            MediaModel mediaModel = next;
            if (mediaModel != null) {
                uploadPicData.setWidth(mediaModel.getWidth());
                uploadPicData.setHeight(mediaModel.getHeight());
            }
            uploadPicData.setStickerId(((UploadPicStickerScanManager) aLambdaS1032S0100000_50.l0).LJIIJJI);
            UploadPicStickerScanManager uploadPicStickerScanManager = (UploadPicStickerScanManager) aLambdaS1032S0100000_50.l0;
            if (uploadPicStickerScanManager.LJIIJJI != null) {
                C1DWT c1dwt = C1DWT.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("resultActionWithBach, path: ");
                sb.append(path);
                ToolsLogUtil.i(c1dwt, "aigc_unify", StringBuilderCache.release(sb));
                uploadPicStickerScanManager.LJI(uploadPicData);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS1032S0100000_50 aLambdaS1032S0100000_50, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        String errMsg = (String) obj3;
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        if (iIntValue != 0) {
            switch (iIntValue) {
                case 3:
                    ((CheckSubscribeFeedApiHandler) aLambdaS1032S0100000_50.l0).callbackHostPermissionControl();
                    break;
                case 4:
                    ((CheckSubscribeFeedApiHandler) aLambdaS1032S0100000_50.l0).callbackNoPermission();
                    break;
                case 5:
                    ((CheckSubscribeFeedApiHandler) aLambdaS1032S0100000_50.l0).callbackNotLogin();
                    break;
                case 6:
                    ((CheckSubscribeFeedApiHandler) aLambdaS1032S0100000_50.l0).callbackInvalidType();
                    break;
                case 7:
                    ((CheckSubscribeFeedApiHandler) aLambdaS1032S0100000_50.l0).callbackInvalidParams();
                    break;
                case 8:
                    ((CheckSubscribeFeedApiHandler) aLambdaS1032S0100000_50.l0).callbackNetworkError();
                    break;
                case 9:
                    ((CheckSubscribeFeedApiHandler) aLambdaS1032S0100000_50.l0).callbackServiceError(errMsg);
                    break;
            }
        } else {
            CheckSubscribeFeedApiHandler checkSubscribeFeedApiHandler = (CheckSubscribeFeedApiHandler) aLambdaS1032S0100000_50.l0;
            C2300961EvD c2300961EvD = new C2300961EvD();
            c2300961EvD.LIZ.put("status", Boolean.valueOf(zBooleanValue));
            c2300961EvD.LIZ.put("errNo", 0);
            c2300961EvD.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "ok");
            checkSubscribeFeedApiHandler.callbackOk(c2300961EvD.LIZ);
        }
        return Unit.INSTANCE;
    }
}
