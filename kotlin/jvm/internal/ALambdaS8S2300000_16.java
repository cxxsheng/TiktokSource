package kotlin.jvm.internal;

import X.C0QUF;
import X.C0QUG;
import X.C0T61;
import X.C526060KdN;
import X.C684050Qlc;
import X.InterfaceC682730QjU;
import X.InterfaceC705870Rfi;
import android.graphics.Bitmap;
import com.bytedance.ilasdk.jni.Face;
import com.ss.android.ugc.aweme.album.als.search.SearchPageStatus;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.scan.qrcode.QRCodeResultHandler;
import com.ss.android.ugc.aweme.shortvideo.scan.result.QRCodeItem;
import com.ss.android.ugc.aweme.shortvideo.scan.result.ScanResult;
import com.ss.android.ugc.gamora.recorder.bottom.StoryBaseRecordBottomTabComponent;
import io.reactivex.ObservableEmitter;
import java.util.ArrayList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public class ALambdaS8S2300000_16 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS8S2300000_16 aLambdaS8S2300000_16, Object obj) {
        InterfaceC705870Rfi monitor = (InterfaceC705870Rfi) obj;
        Intrinsics.checkNotNullParameter(monitor, "$this$monitor");
        monitor.LIZ(aLambdaS8S2300000_16.l3, aLambdaS8S2300000_16.s0);
        Function1 function1 = (Function1) aLambdaS8S2300000_16.l2;
        if (function1 != null) {
            function1.invoke(monitor);
        }
        monitor.step(aLambdaS8S2300000_16.s1, (Long) aLambdaS8S2300000_16.l4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS8S2300000_16 aLambdaS8S2300000_16, Object obj) {
        InterfaceC682730QjU recordPermissionComponent = (InterfaceC682730QjU) obj;
        Intrinsics.checkNotNullParameter(recordPermissionComponent, "recordPermissionComponent");
        CreativeMonitorExperiment.LJFF("change_record_mode", C0T61.LIZIZ((ShortVideoContext) aLambdaS8S2300000_16.l3), new ALambdaS8S2400000_16((ShortVideoContext) aLambdaS8S2300000_16.l3, (ShortVideoContext) aLambdaS8S2300000_16.l4, (Ref.ObjectRef<String>) aLambdaS8S2300000_16.l2, (Ref.ObjectRef<String>) aLambdaS8S2300000_16.s1, aLambdaS8S2300000_16.s0, (String) recordPermissionComponent, (InterfaceC682730QjU) 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS8S2300000_16 aLambdaS8S2300000_16, Object obj) {
        InterfaceC682730QjU recordPermissionComponent = (InterfaceC682730QjU) obj;
        Intrinsics.checkNotNullParameter(recordPermissionComponent, "recordPermissionComponent");
        CreativeMonitorExperiment.LJFF("change_record_mode", C0T61.LIZIZ(((StoryBaseRecordBottomTabComponent) aLambdaS8S2300000_16.l4).getShortVideoContext()), new ALambdaS8S2400000_16((StoryBaseRecordBottomTabComponent) aLambdaS8S2300000_16.l4, (StoryBaseRecordBottomTabComponent) aLambdaS8S2300000_16.l3, (Ref.ObjectRef<String>) aLambdaS8S2300000_16.l2, (Ref.ObjectRef<String>) aLambdaS8S2300000_16.s1, aLambdaS8S2300000_16.s0, (String) recordPermissionComponent, (InterfaceC682730QjU) 4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S2300000_16 aLambdaS8S2300000_16, Object obj) {
        C0QUF setState = (C0QUF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        SearchPageStatus searchPageStatus = SearchPageStatus.SEARCH_TAG_RESULT_PAGE;
        String string = new StringBuilder(aLambdaS8S2300000_16.s1).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        List<MyMediaModel> listEmptyList = setState.LJ.get(aLambdaS8S2300000_16.s0);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return C0QUF.LIZ(setState, new C526060KdN(listEmptyList, false, null, null, 14), searchPageStatus, null, string, null, TuplesKt.to((MyMediaModel) aLambdaS8S2300000_16.l4, (Face) aLambdaS8S2300000_16.l3), null, null, null, false, null, null, null, null, null, null, (C0QUG) aLambdaS8S2300000_16.l2, null, null, null, null, null, 4128724);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S2300000_16 aLambdaS8S2300000_16, Object obj) {
        C0QUF postState = (C0QUF) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        SearchPageStatus searchPageStatus = SearchPageStatus.SEARCH_TAG_RESULT_PAGE;
        String string = new StringBuilder(aLambdaS8S2300000_16.s1).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        List<MyMediaModel> listEmptyList = postState.LJ.get(aLambdaS8S2300000_16.s0);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return C0QUF.LIZ(postState, new C526060KdN(listEmptyList, false, null, null, 14), searchPageStatus, null, string, null, TuplesKt.to((MyMediaModel) aLambdaS8S2300000_16.l4, (Face) aLambdaS8S2300000_16.l3), null, null, null, false, null, null, null, null, null, null, (C0QUG) aLambdaS8S2300000_16.l2, null, null, null, null, null, 4128724);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS8S2300000_16 aLambdaS8S2300000_16, Object obj) {
        List<ScanResult> list = (List) obj;
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(list);
        Bitmap bitmap = (Bitmap) aLambdaS8S2300000_16.l2;
        for (ScanResult scanResult : list) {
            if (scanResult instanceof QRCodeItem) {
                if (bitmap != null) {
                    ((QRCodeItem) scanResult).setCurrentPreViewFrame(bitmap);
                }
                arrayList.add(scanResult);
            }
        }
        if (!arrayList.isEmpty()) {
            Object obj2 = arrayList.get(0);
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            C684050Qlc c684050Qlc = C684050Qlc.LIZ;
            String str = aLambdaS8S2300000_16.s1;
            c684050Qlc.getClass();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            C684050Qlc.LIZJ = str;
            ((QRCodeResultHandler) aLambdaS8S2300000_16.l4).SK((QRCodeItem) obj2, false, aLambdaS8S2300000_16.s0, aLambdaS8S2300000_16.s1, true);
            ((ObservableEmitter) aLambdaS8S2300000_16.l3).onNext(Unit.INSTANCE);
            ((ObservableEmitter) aLambdaS8S2300000_16.l3).onComplete();
        } else {
            ((ObservableEmitter) aLambdaS8S2300000_16.l3).tryOnError(new Throwable("no result"));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS8S2300000_16(ShortVideoContext shortVideoContext, ShortVideoContext shortVideoContext2, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, String str, String str2) {
        super(1);
        this.$t = str2;
        this.l3 = shortVideoContext;
        this.l4 = shortVideoContext2;
        this.l2 = objectRef;
        this.s1 = objectRef2;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S2300000_16(String str, String str2, MyMediaModel myMediaModel, Face face, C0QUG c0qug, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l4 = myMediaModel;
        this.l3 = face;
        this.l2 = c0qug;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS8S2300000_16(Object obj, Object obj2, String str, Function1<? super InterfaceC705870Rfi, Unit> function1, String str2, Long l) {
        super(1);
        this.$t = l;
        this.l3 = obj;
        this.s0 = obj2;
        this.l2 = str;
        this.s1 = function1;
        this.l4 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS8S2300000_16(String str, String str2, QRCodeResultHandler qRCodeResultHandler, String str3, ObservableEmitter<Unit> observableEmitter, Bitmap bitmap) {
        super(1);
        this.$t = bitmap;
        this.s1 = str;
        this.l4 = str2;
        this.s0 = qRCodeResultHandler;
        this.l3 = str3;
        this.l2 = observableEmitter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS8S2300000_16(StoryBaseRecordBottomTabComponent storyBaseRecordBottomTabComponent, StoryBaseRecordBottomTabComponent storyBaseRecordBottomTabComponent2, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, String str, String str2) {
        super(1);
        this.$t = str2;
        this.l4 = storyBaseRecordBottomTabComponent;
        this.l3 = storyBaseRecordBottomTabComponent2;
        this.l2 = objectRef;
        this.s1 = objectRef2;
        this.s0 = str;
    }
}
