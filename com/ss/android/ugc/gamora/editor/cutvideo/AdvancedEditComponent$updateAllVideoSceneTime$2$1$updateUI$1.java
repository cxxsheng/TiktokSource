package com.ss.android.ugc.gamora.editor.cutvideo;

import X.C0S1H;
import X.C0S6U;
import X.C2268221DjV;
import X.C701690RXo;
import X.InterfaceC709170Rl2;
import X.InterfaceC730710Seg;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.cutvideo.AdvancedEditComponent$updateAllVideoSceneTime$2$1$updateUI$1", f = "AdvancedEditApiComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class AdvancedEditComponent$updateAllVideoSceneTime$2$1$updateUI$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<VideoSegment> $segment;
    public int label;
    public final /* synthetic */ AdvancedEditComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AdvancedEditComponent$updateAllVideoSceneTime$2$1$updateUI$1(AdvancedEditComponent advancedEditComponent, List<? extends VideoSegment> list, Continuation<? super AdvancedEditComponent$updateAllVideoSceneTime$2$1$updateUI$1> continuation) {
        super(2, continuation);
        this.this$0 = advancedEditComponent;
        this.$segment = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdvancedEditComponent$updateAllVideoSceneTime$2$1$updateUI$1(this.this$0, this.$segment, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C0S1H c0s1hQ0 = this.this$0.Q0();
            if (c0s1hQ0 != null) {
                int duration = c0s1hQ0.getDuration();
                AdvancedEditComponent advancedEditComponent = this.this$0;
                ((InterfaceC709170Rl2) advancedEditComponent.q.getValue()).of(duration);
                InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) advancedEditComponent.r.getValue();
                if (interfaceC730710Seg != null) {
                    interfaceC730710Seg.k61(duration);
                }
            }
            List<VideoSegment> listLJ = this.this$0.u.LJ();
            ((ArrayList) this.this$0.y).clear();
            List<C0S6U> list = this.this$0.y;
            Intrinsics.checkNotNullParameter(listLJ, "<this>");
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listLJ) {
                if (true ^ ((VideoSegment) obj2).j) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                VideoSegment videoSegment = (VideoSegment) it.next();
                videoSegment.LJ();
                videoSegment.LJIIIIZZ();
                videoSegment.LJII();
                arrayList2.add(new Object() { // from class: X.0S6U
                });
            }
            ((ArrayList) list).addAll(arrayList2);
            AdvancedEditComponent advancedEditComponent2 = this.this$0;
            if (advancedEditComponent2.v) {
                advancedEditComponent2.u.LIZ();
                advancedEditComponent2.v = false;
            }
            this.this$0.U0();
            AdvancedEditComponent advancedEditComponent3 = this.this$0;
            advancedEditComponent3.getClass();
            AVMusic aVMusic = C701690RXo.LJ().LIZ;
            if (aVMusic != null) {
                advancedEditComponent3.T0().musicId = aVMusic.getMusicId();
                advancedEditComponent3.T0().previewStartTime = aVMusic.getPreviewStartTime();
                advancedEditComponent3.T0().getEditMusicModel().setCommerceMusic(aVMusic.isCommerceMusic());
                advancedEditComponent3.T0().getEditMusicModel().setOriginalSound(aVMusic.isOriginalSound());
                advancedEditComponent3.T0().mId3Album = aVMusic.getAlbum();
                advancedEditComponent3.T0().mId3Title = aVMusic.getName();
                advancedEditComponent3.T0().mId3Author = aVMusic.getSinger();
                advancedEditComponent3.T0().mMusicType = C2268221DjV.LIZ().LJLJLLL().LIZJ(aVMusic.getMusicType()) ? 1 : 0;
            }
            String uploadPath = this.this$0.T0().getEditMusicModel().getUploadPath();
            if ((uploadPath == null || uploadPath.length() == 0) && this.$segment != null) {
                this.this$0.V0();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
