package kotlin.jvm.internal;

import X.AbstractC377830Eks;
import X.C0R63;
import X.C376900EjN;
import X.C377390EkA;
import X.C377420EkD;
import X.C377700Ekf;
import X.C377780Ekn;
import X.C377810Ekq;
import X.C377860Ekv;
import X.C377910El0;
import X.C378090ElI;
import X.C378200ElT;
import X.C378260ElZ;
import X.C378450Els;
import X.C378650EmC;
import X.C379650Eno;
import X.C381070Eq6;
import X.C381800ErH;
import X.C381810ErI;
import X.C384080Eux;
import X.C385980Ey1;
import X.C386080EyB;
import X.C386170EyK;
import X.C418540GMn;
import X.C704590Rde;
import X.InterfaceC376690Ej2;
import X.InterfaceC377530EkO;
import X.InterfaceC377890Eky;
import android.graphics.Bitmap;
import androidx.lifecycle.LifecycleOwnerKt;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.aweme.detector.EnablePropTrayPreviewUsePath;
import com.ss.android.ugc.aweme.experiment.EnableUploadStickerDecodeFix;
import com.ss.android.ugc.aweme.localize.core.storage.common.StorageOperateParam;
import com.ss.android.ugc.aweme.localize.core.storage.db.DbTableOperateProxy;
import com.ss.android.ugc.aweme.localize.data.database.wcdb.WCDBTableDao;
import com.ss.android.ugc.aweme.localize.service.integrate.database.LocalizeColumnType;
import com.ss.android.ugc.aweme.localize.service.storage.read.TableReader;
import com.ss.android.ugc.aweme.localize.storage.LocalizeConflictStrategy;
import com.ss.android.ugc.aweme.localize.storage.model.LocalizeDataNetScene;
import com.ss.android.ugc.aweme.resize.ImageResizeState;
import com.ss.android.ugc.aweme.resize.StickerBitmapResizeHelperKt;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent$animateImagePathsToPreview$1;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.UploadPicStickerMessageModule;
import com.ss.android.ugc.aweme.usercenter.internal.logic.TableUnifyStateManager;
import com.ss.android.ugc.aweme.usercenter.internal.storage.db.MemoryAndDbWriteOperate;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.tencent.wcdb.base.Value;
import com.tencent.wcdb.core.Table;
import com.tencent.wcdb.winq.Column;
import com.tencent.wcdb.winq.ColumnType;
import com.tencent.wcdb.winq.Expression;
import com.tencent.wcdb.winq.ResultColumnConvertible;
import com.tencent.wcdb.winq.StatementSelect;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public class ALambdaS129S0400000_8 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS129S0400000_8(C377810Ekq c377810Ekq, C377810Ekq c377810Ekq2, WCDBTableDao<E> wCDBTableDao, Value[] valueArr, Column[] columnArr) {
        super(0);
        this.$t = columnArr;
        this.l2 = c377810Ekq;
        this.l3 = c377810Ekq2;
        this.l1 = wCDBTableDao;
        this.l0 = valueArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS129S0400000_8(TableReader tableReader, TableReader<V> tableReader2, List<String> list, AbstractC377830Eks abstractC377830Eks, C377860Ekv c377860Ekv) {
        super(0);
        this.$t = c377860Ekv;
        this.l3 = tableReader;
        this.l0 = tableReader2;
        this.l1 = list;
        this.l2 = abstractC377830Eks;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS129S0400000_8(Effect effect, Effect effect2, RecordStickerLogicComponent recordStickerLogicComponent, List<MediaData> list, List<MediaData> list2) {
        super(0);
        this.$t = list2;
        this.l2 = effect;
        this.l3 = effect2;
        this.l1 = recordStickerLogicComponent;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS129S0400000_8(Object obj, Object obj2, C385980Ey1<Object, Object> c385980Ey1, Object obj3, C386080EyB<Object> c386080EyB) {
        super(0);
        this.$t = c386080EyB;
        this.l1 = obj;
        this.l3 = obj2;
        this.l2 = c385980Ey1;
        this.l0 = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS129S0400000_8 aLambdaS129S0400000_8) {
        String str;
        String str2 = ((DbTableOperateProxy) aLambdaS129S0400000_8.l3).LIZ;
        StorageOperateParam storageOperateParam = (StorageOperateParam) aLambdaS129S0400000_8.l1;
        LocalizeDataNetScene localizeDataNetScene = storageOperateParam.LIZJ;
        C377860Ekv c377860Ekv = storageOperateParam.LIZ;
        if (c377860Ekv == null || (str = c377860Ekv.LIZ) == null) {
            str = storageOperateParam.LIZIZ;
        }
        return new C378450Els(str2, localizeDataNetScene, str, (List) aLambdaS129S0400000_8.l2, (List) aLambdaS129S0400000_8.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS129S0400000_8 aLambdaS129S0400000_8) {
        return C377420EkD.LIZ(C376900EjN.LIZ(((TableReader) aLambdaS129S0400000_8.l3).LIZ).LIZLLL().LJIIJ((List) aLambdaS129S0400000_8.l0, (AbstractC377830Eks) aLambdaS129S0400000_8.l1, C377390EkA.LIZ((C377860Ekv) aLambdaS129S0400000_8.l2)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS129S0400000_8 aLambdaS129S0400000_8) {
        C378090ElI<Unit> c378090ElILJFF = ((C377700Ekf) aLambdaS129S0400000_8.l3).LJFF((C377860Ekv) aLambdaS129S0400000_8.l2);
        if (c378090ElILJFF == null) {
            return C377420EkD.LIZ(((C377700Ekf) aLambdaS129S0400000_8.l3).LJI().LJII((AbstractC377830Eks) aLambdaS129S0400000_8.l0, C377390EkA.LIZ((C377860Ekv) aLambdaS129S0400000_8.l2), (Function1) aLambdaS129S0400000_8.l1));
        }
        return c378090ElILJFF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS129S0400000_8 aLambdaS129S0400000_8) {
        C378090ElI<Unit> c378090ElILJFF = ((C377700Ekf) aLambdaS129S0400000_8.l3).LJFF((C377860Ekv) aLambdaS129S0400000_8.l2);
        if (c378090ElILJFF == null) {
            return C377420EkD.LIZ(((C377700Ekf) aLambdaS129S0400000_8.l3).LJI().LIZ((List) aLambdaS129S0400000_8.l1, C377390EkA.LIZ((C377860Ekv) aLambdaS129S0400000_8.l2), (InterfaceC377890Eky) aLambdaS129S0400000_8.l0));
        }
        return c378090ElILJFF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS129S0400000_8 aLambdaS129S0400000_8) {
        C378090ElI<Unit> c378090ElILJFF = ((C377700Ekf) aLambdaS129S0400000_8.l3).LJFF((C377860Ekv) aLambdaS129S0400000_8.l2);
        if (c378090ElILJFF == null) {
            return C377420EkD.LIZ(((C377700Ekf) aLambdaS129S0400000_8.l3).LJI().LJIIIZ((C377910El0) aLambdaS129S0400000_8.l0, (AbstractC377830Eks) aLambdaS129S0400000_8.l1, C377390EkA.LIZ((C377860Ekv) aLambdaS129S0400000_8.l2)));
        }
        return c378090ElILJFF;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS129S0400000_8 aLambdaS129S0400000_8) {
        if (!Intrinsics.areEqual(aLambdaS129S0400000_8.l1, ((C385980Ey1) aLambdaS129S0400000_8.l3).a) || !Intrinsics.areEqual(aLambdaS129S0400000_8.l2, ((C385980Ey1) aLambdaS129S0400000_8.l3).b)) {
            C385980Ey1 c385980Ey1 = (C385980Ey1) aLambdaS129S0400000_8.l3;
            ?? r4 = aLambdaS129S0400000_8.l1;
            ?? r3 = aLambdaS129S0400000_8.l2;
            C386080EyB c386080EyB = (C386080EyB) aLambdaS129S0400000_8.l0;
            c385980Ey1.a = r4;
            c385980Ey1.b = r3;
            c385980Ey1.e = c386080EyB;
            c385980Ey1.f = new C386170EyK<>(c386080EyB, c385980Ey1.c, r4, r3);
            c385980Ey1.j.LIZIZ.setValue(Boolean.TRUE);
            c385980Ey1.g = false;
            c385980Ey1.h = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS129S0400000_8 aLambdaS129S0400000_8) {
        boolean zLJI = ((MemoryAndDbWriteOperate) aLambdaS129S0400000_8.l3).LIZLLL.LJI((List) aLambdaS129S0400000_8.l2, (Function1) aLambdaS129S0400000_8.l0);
        if (!((List) aLambdaS129S0400000_8.l2).isEmpty()) {
            PublishSubject<C379650Eno> publishSubject = TableUnifyStateManager.LIZ;
            TableUnifyStateManager.LIZ(((MemoryAndDbWriteOperate) aLambdaS129S0400000_8.l3).LIZIZ.getApiTable(), new ALambdaS282S0300000_8((MemoryAndDbWriteOperate) aLambdaS129S0400000_8.l3, (C378650EmC) aLambdaS129S0400000_8.l1, (C378650EmC) aLambdaS129S0400000_8.l2, (List<String>) 47));
        }
        return Boolean.valueOf(zLJI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.tencent.wcdb.winq.Expression] */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS129S0400000_8 aLambdaS129S0400000_8) {
        Value valueLIZLLL = C381810ErI.LIZLLL(((C377910El0) aLambdaS129S0400000_8.l0).LIZIZ);
        C377810Ekq c377810Ekq = (C377810Ekq) aLambdaS129S0400000_8.l2;
        InterfaceC376690Ej2 interfaceC376690Ej2 = c377810Ekq.LIZIZ;
        if (c377810Ekq.LIZ) {
            ((WCDBTableDao) aLambdaS129S0400000_8.l3).LJIIJ().updateValue(valueLIZLLL, new Column(((C377910El0) aLambdaS129S0400000_8.l0).LIZ));
        } else if (interfaceC376690Ej2 != null) {
            Object objLIZ = C381070Eq6.LIZ(interfaceC376690Ej2);
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS129S0400000_8.l1;
            WCDBTableDao wCDBTableDao = (WCDBTableDao) aLambdaS129S0400000_8.l3;
            C377910El0 c377910El0 = (C377910El0) aLambdaS129S0400000_8.l0;
            if (Result.m1873isSuccessimpl(objLIZ)) {
                ?? r3 = (Expression) objLIZ;
                objectRef.element = r3;
                wCDBTableDao.LJIIJ().updateValue(valueLIZLLL, new Column(c377910El0.LIZ), (Expression) r3);
            }
            if (Result.m1872isFailureimpl(objLIZ)) {
                throw new RuntimeException("CompareConditionTransfer failed");
            }
        } else {
            throw new RuntimeException("invalid param, condition null");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS129S0400000_8 aLambdaS129S0400000_8) {
        C377810Ekq c377810Ekq = (C377810Ekq) aLambdaS129S0400000_8.l2;
        if (c377810Ekq.LIZ) {
            ((WCDBTableDao) aLambdaS129S0400000_8.l3).LJIIJ().updateRow((Value[]) aLambdaS129S0400000_8.l1, (Column[]) aLambdaS129S0400000_8.l0);
        } else {
            InterfaceC376690Ej2 interfaceC376690Ej2 = c377810Ekq.LIZIZ;
            if (interfaceC376690Ej2 != null) {
                Object objLIZ = C381070Eq6.LIZ(interfaceC376690Ej2);
                if (Result.m1873isSuccessimpl(objLIZ)) {
                    Table tableLJIIJ = ((WCDBTableDao) aLambdaS129S0400000_8.l3).LJIIJ();
                    Value[] valueArr = (Value[]) aLambdaS129S0400000_8.l1;
                    Column[] columnArr = (Column[]) aLambdaS129S0400000_8.l0;
                    if (Result.m1872isFailureimpl(objLIZ)) {
                        objLIZ = null;
                    }
                    tableLJIIJ.updateRow(valueArr, columnArr, (Expression) objLIZ);
                }
            }
            throw new RuntimeException("CompareConditionTransfer failed");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS129S0400000_8 aLambdaS129S0400000_8) {
        C378090ElI<Unit> c378090ElILJFF = ((C377700Ekf) aLambdaS129S0400000_8.l3).LJFF((C377860Ekv) aLambdaS129S0400000_8.l1);
        if (c378090ElILJFF == null) {
            if (((LocalizeConflictStrategy) aLambdaS129S0400000_8.l2) == LocalizeConflictStrategy.KeepOld) {
                return C377420EkD.LIZ(((C377700Ekf) aLambdaS129S0400000_8.l3).LJI().LIZ((List) aLambdaS129S0400000_8.l0, C377390EkA.LIZ((C377860Ekv) aLambdaS129S0400000_8.l1), new InterfaceC377890Eky<InterfaceC377530EkO>() { // from class: X.0Ekt
                    @Override // X.InterfaceC377890Eky
                    public final Object LIZ(InterfaceC377530EkO old, InterfaceC377530EkO interfaceC377530EkO) {
                        Intrinsics.checkNotNullParameter(old, "old");
                        Intrinsics.checkNotNullParameter(interfaceC377530EkO, "new");
                        return old;
                    }
                }));
            }
            return C377420EkD.LIZ(((C377700Ekf) aLambdaS129S0400000_8.l3).LJI().LIZIZ((List) aLambdaS129S0400000_8.l0, C377390EkA.LIZ((C377860Ekv) aLambdaS129S0400000_8.l1)));
        }
        return c378090ElILJFF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS129S0400000_8 aLambdaS129S0400000_8) {
        String unzipPath;
        int i;
        C384080Eux c384080EuxLJJII;
        String str;
        if (C418540GMn.LJJJLL((Effect) aLambdaS129S0400000_8.l2) && EnablePropTrayPreviewUsePath.LIZ() && (str = ((RecordStickerLogicComponent) aLambdaS129S0400000_8.l3).H1) != null && str.length() != 0) {
            ((RecordStickerLogicComponent) aLambdaS129S0400000_8.l3).N0().setRenderCacheString("use_media_path", "true");
            RecordStickerLogicComponent recordStickerLogicComponent = (RecordStickerLogicComponent) aLambdaS129S0400000_8.l3;
            List list = (List) aLambdaS129S0400000_8.l1;
            List list2 = (List) aLambdaS129S0400000_8.l0;
            Effect effect = (Effect) aLambdaS129S0400000_8.l2;
            recordStickerLogicComponent.getClass();
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(recordStickerLogicComponent), null, null, new RecordStickerLogicComponent$animateImagePathsToPreview$1(list2, recordStickerLogicComponent, list, effect, null), 3, null);
        } else {
            ((RecordStickerLogicComponent) aLambdaS129S0400000_8.l3).N0().setRenderCacheString("use_media_path", "false");
            RecordStickerLogicComponent recordStickerLogicComponent2 = (RecordStickerLogicComponent) aLambdaS129S0400000_8.l3;
            UploadPicStickerMessageModule uploadPicStickerMessageModule = (UploadPicStickerMessageModule) C0R63.LIZJ(recordStickerLogicComponent2.a, recordStickerLogicComponent2.b).get(UploadPicStickerMessageModule.class);
            int[] iArrLJII = C704590Rde.LJII();
            if (iArrLJII == null || iArrLJII.length != 2) {
                iArrLJII = new int[]{OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H};
            }
            RecordStickerLogicComponent recordStickerLogicComponent3 = (RecordStickerLogicComponent) aLambdaS129S0400000_8.l3;
            Effect effect2 = (Effect) aLambdaS129S0400000_8.l2;
            if (effect2 != null) {
                unzipPath = effect2.getUnzipPath();
            } else {
                unzipPath = null;
            }
            if (((Boolean) EnableUploadStickerDecodeFix.LIZ.getValue()).booleanValue()) {
                i = 4;
            } else {
                i = 3;
            }
            recordStickerLogicComponent3.getClass();
            Pair pairZ1 = RecordStickerLogicComponent.z1(i, unzipPath, iArrLJII);
            final ALambdaS170S0400000_8 aLambdaS170S0400000_8 = new ALambdaS170S0400000_8(uploadPicStickerMessageModule, (UploadPicStickerMessageModule) aLambdaS129S0400000_8.l0, (List<MediaData>) aLambdaS129S0400000_8.l1, (List<MediaData>) aLambdaS129S0400000_8.l3, (RecordStickerLogicComponent) 2);
            Effect effect3 = (Effect) aLambdaS129S0400000_8.l2;
            if (effect3 != null && (c384080EuxLJJII = C418540GMn.LJJII(effect3)) != null) {
                StickerBitmapResizeHelperKt.LIZIZ(LifecycleOwnerKt.getLifecycleScope((RecordStickerLogicComponent) aLambdaS129S0400000_8.l3), (List) aLambdaS129S0400000_8.l0, c384080EuxLJJII, aLambdaS170S0400000_8);
            } else {
                final List mediaList = (List) aLambdaS129S0400000_8.l0;
                final int[] compileSize = (int[]) pairZ1.getFirst();
                final int iIntValue = ((Number) pairZ1.getSecond()).intValue();
                String str2 = StickerBitmapResizeHelperKt.LIZ;
                Intrinsics.checkNotNullParameter(mediaList, "mediaList");
                Intrinsics.checkNotNullParameter(compileSize, "compileSize");
                if (mediaList.isEmpty()) {
                    aLambdaS170S0400000_8.invoke(ImageResizeState.UNKNOWN, CollectionsKt__CollectionsKt.emptyList());
                } else {
                    final ArrayList arrayList = new ArrayList();
                    aLambdaS170S0400000_8.invoke(ImageResizeState.START, arrayList);
                    Task.callInBackground(new Callable() { // from class: X.0EeI
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            int i2;
                            VEFrame vEFrameCreateByteBufferFrame;
                            try {
                                List<MediaData> list3 = mediaList;
                                int i3 = iIntValue;
                                int[] iArr = compileSize;
                                List<VEFrame> list4 = arrayList;
                                for (MediaData mediaData : list3) {
                                    if (Intrinsics.areEqual(FileAdapterUtils.LJIIJJI(mediaData.LIZ), "image/png")) {
                                        i2 = 4;
                                    } else {
                                        i2 = i3;
                                    }
                                    Bitmap bitmapLIZJ = C542850LAq.LIZJ(mediaData.LIZ, iArr[0], iArr[1], i2, Bitmap.Config.ARGB_8888, ((Boolean) EnableUploadStickerDecodeFix.LIZ.getValue()).booleanValue());
                                    if (bitmapLIZJ != null && (vEFrameCreateByteBufferFrame = VEFrame.createByteBufferFrame(bitmapLIZJ, System.currentTimeMillis())) != null) {
                                        list4.add(vEFrameCreateByteBufferFrame);
                                    }
                                    C540660L2f.LJI(bitmapLIZJ);
                                }
                                ThreadExtensionKt.LIZLLL(0L, new ALambdaS282S0300000_8((List) mediaList, (List<MediaData>) arrayList, (List<VEFrame>) aLambdaS170S0400000_8, (Function2<? super ImageResizeState, ? super List<? extends VEFrame>, Unit>) 46));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.res23.StickerBitmapResizeHelperKt$resizeStickerImageAsync$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                                ThreadExtensionKt.LIZLLL(0L, new ALambdaS533S0200000_8((Function2) aLambdaS170S0400000_8, (Function2<? super ImageResizeState, ? super List<? extends VEFrame>, Unit>) arrayList, (List<VEFrame>) 57));
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS129S0400000_8 aLambdaS129S0400000_8) {
        List<Value[]> allRowsFromStatement;
        List<C378200ElT> list;
        int i;
        C378200ElT c378200ElT;
        List list2 = (List) aLambdaS129S0400000_8.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new Column((String) it.next()));
        }
        Column[] columnArr = (Column[]) arrayList.toArray(new Column[0]);
        C377810Ekq c377810Ekq = (C377810Ekq) aLambdaS129S0400000_8.l2;
        InterfaceC376690Ej2 interfaceC376690Ej2 = c377810Ekq.LIZIZ;
        C378260ElZ c378260ElZ = c377810Ekq.LIZJ;
        if (c377810Ekq.LIZ) {
            if (c378260ElZ == null) {
                allRowsFromStatement = ((WCDBTableDao) aLambdaS129S0400000_8.l3).LJIIJ().getAllRows(columnArr);
            } else {
                StatementSelect statementSelect = new StatementSelect();
                statementSelect.select((ResultColumnConvertible[]) Arrays.copyOf(columnArr, columnArr.length));
                statementSelect.from(((WCDBTableDao) aLambdaS129S0400000_8.l3).LJIIJ().getTableName());
                C381810ErI.LIZIZ(statementSelect, c378260ElZ);
                allRowsFromStatement = ((WCDBTableDao) aLambdaS129S0400000_8.l3).LJIIJ().getAllRowsFromStatement(statementSelect);
            }
        } else if (interfaceC376690Ej2 != null) {
            ?? LIZ = C381070Eq6.LIZ(interfaceC376690Ej2);
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS129S0400000_8.l1;
            if (Result.m1873isSuccessimpl(LIZ)) {
                objectRef.element = LIZ;
            }
            if (!Result.m1872isFailureimpl(LIZ)) {
                if (((C377810Ekq) aLambdaS129S0400000_8.l2).LIZJ == null) {
                    Table tableLJIIJ = ((WCDBTableDao) aLambdaS129S0400000_8.l3).LJIIJ();
                    boolean zM1872isFailureimpl = Result.m1872isFailureimpl(LIZ);
                    Expression expression = LIZ;
                    if (zM1872isFailureimpl) {
                        expression = null;
                    }
                    allRowsFromStatement = tableLJIIJ.getAllRows(columnArr, expression);
                } else {
                    StatementSelect statementSelect2 = new StatementSelect();
                    statementSelect2.select((ResultColumnConvertible[]) Arrays.copyOf(columnArr, columnArr.length));
                    statementSelect2.from(((WCDBTableDao) aLambdaS129S0400000_8.l3).LJIIJ().getTableName());
                    boolean zM1872isFailureimpl2 = Result.m1872isFailureimpl(LIZ);
                    Expression expression2 = LIZ;
                    if (zM1872isFailureimpl2) {
                        expression2 = null;
                    }
                    statementSelect2.where(expression2);
                    C381810ErI.LIZIZ(statementSelect2, c378260ElZ);
                    allRowsFromStatement = ((WCDBTableDao) aLambdaS129S0400000_8.l3).LJIIJ().getAllRowsFromStatement(statementSelect2);
                }
            } else {
                throw new RuntimeException("CompareConditionTransfer failed");
            }
        } else {
            throw new RuntimeException("invalid param, condition null");
        }
        Intrinsics.checkNotNull(allRowsFromStatement);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(allRowsFromStatement, 10));
        for (Value[] valueArr : allRowsFromStatement) {
            Intrinsics.checkNotNull(valueArr);
            ArrayList arrayList3 = new ArrayList(valueArr.length);
            for (Value from : valueArr) {
                Intrinsics.checkNotNull(from);
                Intrinsics.checkNotNullParameter(from, "from");
                ColumnType type = from.getType();
                if (type == null) {
                    i = -1;
                } else {
                    i = C381800ErH.LIZIZ[type.ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            c378200ElT = new C378200ElT(Float.valueOf(from.getFloat()), LocalizeColumnType.Float);
                        }
                    } else {
                        c378200ElT = new C378200ElT(Long.valueOf(from.getLong()), LocalizeColumnType.Integer);
                    }
                    arrayList3.add(c378200ElT);
                }
                if (i != 3) {
                    if (i != 4) {
                        c378200ElT = new C378200ElT(null, LocalizeColumnType.Null);
                    } else {
                        byte[] blob = from.getBLOB();
                        if (blob != null) {
                            c378200ElT = new C378200ElT(blob, LocalizeColumnType.Blob);
                        } else {
                            c378200ElT = new C378200ElT(null, LocalizeColumnType.Null);
                        }
                    }
                } else if (from.getText() != null) {
                    String text = from.getText();
                    if (text == null) {
                        text = "";
                    }
                    c378200ElT = new C378200ElT(text, LocalizeColumnType.Text);
                } else {
                    c378200ElT = new C378200ElT(null, LocalizeColumnType.Null);
                }
                arrayList3.add(c378200ElT);
            }
            arrayList2.add(new C377780Ekn(arrayList3));
        }
        C377780Ekn c377780Ekn = (C377780Ekn) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList2);
        if (c377780Ekn != null && (list = c377780Ekn.LIZ) != null && (!list.isEmpty()) && list.size() != ((List) aLambdaS129S0400000_8.l0).size()) {
            throw new RuntimeException("result row columns size not equal input");
        }
        return arrayList2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS129S0400000_8(List list, List<String> list2, C377810Ekq c377810Ekq, WCDBTableDao<Object> wCDBTableDao, Ref.ObjectRef<Expression> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l0 = list;
        this.l2 = list2;
        this.l3 = c377810Ekq;
        this.l1 = wCDBTableDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS129S0400000_8(C377910El0 c377910El0, C377910El0 c377910El02, C377810Ekq c377810Ekq, WCDBTableDao<E> wCDBTableDao, Ref.ObjectRef<Expression> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l0 = c377910El0;
        this.l2 = c377910El02;
        this.l3 = c377810Ekq;
        this.l1 = wCDBTableDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS129S0400000_8(MemoryAndDbWriteOperate memoryAndDbWriteOperate, MemoryAndDbWriteOperate<M, E> memoryAndDbWriteOperate2, List<String> list, Function1<? super List<? extends E>, Unit> function1, C378650EmC c378650EmC) {
        super(0);
        this.$t = c378650EmC;
        this.l3 = memoryAndDbWriteOperate;
        this.l2 = memoryAndDbWriteOperate2;
        this.l0 = list;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS129S0400000_8(C377700Ekf c377700Ekf, C377700Ekf<InterfaceC377530EkO> c377700Ekf2, C377860Ekv c377860Ekv, AbstractC377830Eks abstractC377830Eks, Function1<InterfaceC377530EkO, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l3 = c377700Ekf;
        this.l2 = c377700Ekf2;
        this.l0 = c377860Ekv;
        this.l1 = abstractC377830Eks;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS129S0400000_8(C377700Ekf c377700Ekf, C377700Ekf<InterfaceC377530EkO> c377700Ekf2, C377860Ekv c377860Ekv, C377910El0 c377910El0, AbstractC377830Eks abstractC377830Eks) {
        super(0);
        this.$t = abstractC377830Eks;
        this.l3 = c377700Ekf;
        this.l2 = c377700Ekf2;
        this.l0 = c377860Ekv;
        this.l1 = c377910El0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS129S0400000_8(C377700Ekf c377700Ekf, C377700Ekf<InterfaceC377530EkO> c377700Ekf2, C377860Ekv c377860Ekv, List<InterfaceC377530EkO> list, InterfaceC377890Eky<InterfaceC377530EkO> interfaceC377890Eky) {
        super(0);
        this.$t = interfaceC377890Eky;
        this.l3 = c377700Ekf;
        this.l2 = c377700Ekf2;
        this.l1 = c377860Ekv;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS129S0400000_8(C377700Ekf c377700Ekf, C377700Ekf<InterfaceC377530EkO> c377700Ekf2, C377860Ekv c377860Ekv, LocalizeConflictStrategy localizeConflictStrategy, List<InterfaceC377530EkO> list) {
        super(0);
        this.$t = list;
        this.l3 = c377700Ekf;
        this.l1 = c377700Ekf2;
        this.l2 = c377860Ekv;
        this.l0 = localizeConflictStrategy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS129S0400000_8(DbTableOperateProxy dbTableOperateProxy, DbTableOperateProxy<E> dbTableOperateProxy2, StorageOperateParam storageOperateParam, List<? extends E> list, List<String> list2) {
        super(0);
        this.$t = list2;
        this.l3 = dbTableOperateProxy;
        this.l1 = dbTableOperateProxy2;
        this.l2 = storageOperateParam;
        this.l0 = list;
    }
}
