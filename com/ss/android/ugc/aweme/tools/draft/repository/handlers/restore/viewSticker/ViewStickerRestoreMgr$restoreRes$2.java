package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.viewSticker;

import X.C0TWC;
import androidx.core.view.MotionEventCompat;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.viewSticker.ViewStickerRestoreMgr$restoreRes$2", f = "ViewStickerRestoreMgr.kt", i = {0, 0, 0, 0}, l = {MotionEventCompat.AXIS_GENERIC_5}, m = "invokeSuspend", n = {"it", AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "viewWidth", "viewHeight"}, s = {"L$3", "L$4", "I$0", "I$1"})
/* loaded from: classes11.dex */
public final class ViewStickerRestoreMgr$restoreRes$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ Ref.BooleanRef $result;
    public final /* synthetic */ String $stickerDir;
    public final /* synthetic */ int $targetHeight;
    public final /* synthetic */ int $targetWidth;
    public final /* synthetic */ List<C0TWC> $viewStickerRestoreList;
    public int I$0;
    public int I$1;
    public int I$2;
    public int I$3;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ViewStickerRestoreMgr$restoreRes$2(List<? extends C0TWC> list, Ref.BooleanRef booleanRef, int i, int i2, String str, Continuation<? super ViewStickerRestoreMgr$restoreRes$2> continuation) {
        super(2, continuation);
        this.$viewStickerRestoreList = list;
        this.$result = booleanRef;
        this.$targetWidth = i;
        this.$targetHeight = i2;
        this.$stickerDir = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ViewStickerRestoreMgr$restoreRes$2(this.$viewStickerRestoreList, this.$result, this.$targetWidth, this.$targetHeight, this.$stickerDir, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:44:0x00db
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d1 A[Catch: Exception -> 0x00d9, TryCatch #1 {Exception -> 0x00d9, blocks: (B:38:0x00c9, B:40:0x00d1, B:41:0x00d8), top: B:59:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e8  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00c6 -> B:59:0x00c9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00de -> B:28:0x0096). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00e5 -> B:27:0x007a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.viewSticker.ViewStickerRestoreMgr$restoreRes$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
