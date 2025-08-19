package kotlin.jvm.internal;

import X.C05CX;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.helper.SaveLocalExtendedKt;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS1S1001100_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class ALambdaS13S0400100_17 extends Lambda implements Function0 {
    public final int $t;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S0400100_17 aLambdaS13S0400100_17) {
        ((VideoPublishEditModel) aLambdaS13S0400100_17.l1).getSaveLocalModel().setEndCheckPermissionTime(Long.valueOf(System.currentTimeMillis()));
        final Activity activity = (Activity) aLambdaS13S0400100_17.l0;
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS13S0400100_17.l1;
        final long j = aLambdaS13S0400100_17.j4;
        final List list = (List) aLambdaS13S0400100_17.l3;
        Function0 function0 = (Function0) aLambdaS13S0400100_17.l2;
        VideoEditPageMobHelper.LJJIL(videoPublishEditModel, "multi_photo");
        function0.invoke();
        ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService();
        final VideoPublishEditModel videoPublishEditModelMakeCopy = VideoPublishEditModel.makeCopy(videoPublishEditModel);
        videoPublishEditModelMakeCopy.getSaveLocalModel().setSaveLocalType("no_block");
        Intrinsics.checkNotNull(videoPublishEditModelMakeCopy);
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0S8T
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                boolean z;
                VideoPublishEditModel videoPublishEditModel2 = videoPublishEditModelMakeCopy;
                Activity activity2 = activity;
                List<Integer> list2 = list;
                long j2 = j;
                C1G59.LJIILIIL(C0GHI.LIZIZ, "start saveImgsToLocalUseTask");
                EditContextModel editContextModel = videoPublishEditModel2.getEditContextModel();
                Intrinsics.checkNotNull(editContextModel);
                String creationId = editContextModel.getCreationId();
                SaveLocalModel saveLocalModel = videoPublishEditModel2.getSaveLocalModel();
                if (saveLocalModel != null && !saveLocalModel.getNeedMockSuccess()) {
                    z = true;
                } else {
                    z = false;
                }
                if (list2 != null) {
                    List<ImageEditBean> imageAlbumItems = videoPublishEditModel2.getImageAlbumData().getImageAlbumItems();
                    C410370FwG.LIZ(imageAlbumItems);
                    if (!C410370FwG.LIZ(list2)) {
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(imageAlbumItems.get(((Number) it.next()).intValue()));
                        }
                        videoPublishEditModel2.setImageAlbumData(new ImageAlbumData(arrayList, null, null, null));
                    }
                }
                AwemeDraft awemeDraftLIZIZ = SaveLocalExtendedKt.LIZIZ(videoPublishEditModel2);
                if (awemeDraftLIZIZ == null) {
                    C1G59.LJIILIIL(C0GHI.LIZIZ, "copy draft failed");
                    int quickSaveType = videoPublishEditModel2.getQuickSaveType();
                    if (creationId == null) {
                        creationId = "";
                    }
                    ThreadExtensionKt.LIZLLL(0L, AFLambdaS309S0000000_12.get$arr$(424));
                    if (z) {
                        EventBusWrapper.post(new C709130Rky(quickSaveType, j2, creationId, true));
                        return;
                    }
                    return;
                }
                ALambdaS1S1001100_13 aLambdaS1S1001100_13 = null;
                VideoPublishEditModel videoPublishEditModelLIZJ = C750130TNw.LIZJ(awemeDraftLIZIZ, null);
                Intrinsics.checkNotNull(videoPublishEditModelLIZJ);
                SaveLocalExtendedKt.LJFF(videoPublishEditModelLIZJ, videoPublishEditModel2);
                int quickSaveType2 = videoPublishEditModelLIZJ.getQuickSaveType();
                if (z) {
                    aLambdaS1S1001100_13 = new ALambdaS1S1001100_13(creationId, j2, quickSaveType2, 0);
                }
                AVServiceImpl.LIZIZ().saveLocalService().LIZ(activity2, 1, creationId, videoPublishEditModelLIZJ, new C526620KeH(awemeDraftLIZIZ, aLambdaS1S1001100_13));
            }
        });
        VideoEditPageMobHelper.LJJIJIL(videoPublishEditModel, "multi_photo");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS13S0400100_17 r14) {
        /*
            java.lang.Object r0 = r14.l1
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = (com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel) r0
            com.ss.ugc.aweme.creative.SaveLocalModel r2 = r0.getSaveLocalModel()
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.setEndCheckPermissionTime(r0)
            java.lang.Object r11 = r14.l0
            androidx.fragment.app.FragmentActivity r11 = (androidx.fragment.app.FragmentActivity) r11
            java.lang.Object r10 = r14.l1
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r10 = (com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel) r10
            long r12 = r14.j4
            java.lang.Object r6 = r14.l2
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            java.lang.Object r3 = r14.l3
            kotlin.jvm.functions.Function3 r3 = (kotlin.jvm.functions.Function3) r3
            com.ss.android.ugc.aweme.images.ImageAlbumData r0 = r10.getImageAlbumData()
            java.util.List r0 = r0.getImageAlbumItems()
            int r8 = r0.size()
            com.bytedance.ies.abmock.ABManager r1 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r0 = "save_image_to_video_limit"
            r9 = 1
            r7 = 31744(0x7c00, float:4.4483E-41)
            boolean r0 = r1.getBooleanValue(r9, r0, r7, r9)
            if (r0 == 0) goto L83
            java.lang.String r0 = "activity"
            java.lang.Object r1 = r11.getSystemService(r0)
            java.lang.String r0 = "null cannot be cast to non-null type android.app.ActivityManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            android.app.ActivityManager r1 = (android.app.ActivityManager) r1
            android.app.ActivityManager$MemoryInfo r0 = new android.app.ActivityManager$MemoryInfo
            r0.<init>()
            r1.getMemoryInfo(r0)
            long r4 = r0.totalMem
            r0 = 1048576(0x100000, double:5.180654E-318)
            long r4 = r4 / r0
            com.bytedance.ies.abmock.ABManager r2 = com.bytedance.ies.abmock.ABManager.getInstance()
            r1 = 4096(0x1000, float:5.74E-42)
            java.lang.String r0 = "save_image_to_video_max_memory"
            int r0 = r2.getIntValue(r9, r0, r7, r1)
            long r0 = (long) r0
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 >= 0) goto L83
            com.bytedance.ies.abmock.ABManager r2 = com.bytedance.ies.abmock.ABManager.getInstance()
            r1 = 15
            java.lang.String r0 = "save_image_to_video_max_image_count"
            int r0 = r2.getIntValue(r9, r0, r7, r1)
            if (r8 <= r0) goto L83
            r0 = 2131824586(0x7f110fca, float:1.9282004E38)
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZIZ(r0, r11)
        L80:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L83:
            java.lang.String r0 = "slideshow"
            com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper.LJJIL(r10, r0)
            r6.invoke()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            kotlin.jvm.internal.ALambdaS60S0200100_17 r9 = new kotlin.jvm.internal.ALambdaS60S0200100_17
            r14 = 0
            r9.<init>(r10, r11, r12, r14)
            r3.invoke(r1, r0, r9)
            goto L80
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS13S0400100_17.invoke$1(kotlin.jvm.internal.ALambdaS13S0400100_17):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS13S0400100_17) (LINE:100859913) kotlin.jvm.internal.ALambdaS13S0400100_17.l3 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS13S0400100_17(VideoPublishEditModel videoPublishEditModel, VideoPublishEditModel videoPublishEditModel2, Activity activity, long j, List<Integer> list, Function0<C05CX> function0) {
        Object obj;
        super(0);
        this.$t = function0;
        this.l1 = videoPublishEditModel;
        this.l0 = videoPublishEditModel2;
        this.j4 = activity;
        this.l3 = obj;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS13S0400100_17) (LINE:100925449) kotlin.jvm.internal.ALambdaS13S0400100_17.l2 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS13S0400100_17(VideoPublishEditModel videoPublishEditModel, VideoPublishEditModel videoPublishEditModel2, FragmentActivity fragmentActivity, long j, Function0<C05CX> function0, Function3<? super Boolean, ? super Boolean, ? super Function0<Unit>, Unit> function3) {
        Object obj;
        super(0);
        this.$t = function3;
        this.l1 = videoPublishEditModel;
        this.l0 = videoPublishEditModel2;
        this.j4 = fragmentActivity;
        this.l2 = obj;
        this.l3 = function0;
    }
}
