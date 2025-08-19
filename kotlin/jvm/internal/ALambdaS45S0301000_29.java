package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.memories.player.MemoriesPlayerView;
import com.ss.android.ugc.gamora.editor.beauty.EditBeautyBuriedManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS45S0301000_29 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS45S0301000_29 aLambdaS45S0301000_29, Object obj) {
        QLiveData<Boolean> qLiveData;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (aLambdaS45S0301000_29.i3 == 1 && zBooleanValue) {
            MemoriesPlayerView memoriesPlayerView = (MemoriesPlayerView) aLambdaS45S0301000_29.l2;
            memoriesPlayerView.D = Integer.valueOf(memoriesPlayerView.C + 1);
        }
        ((FeedPlayerContext) aLambdaS45S0301000_29.l0).LJJIL((Aweme) aLambdaS45S0301000_29.l1);
        FeedItemFragmentVM feedItemFragmentVM = ((MemoriesPlayerView) aLambdaS45S0301000_29.l2).y;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.i6) != null) {
            qLiveData.postValue(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x005c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[LOOP:1: B:10:0x0031->B:43:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS45S0301000_29 r7, java.lang.Object r8) {
        /*
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r8 = (com.ss.android.ugc.aweme.app.event.EventMapBuilder) r8
            java.lang.String r0 = "$this$creativeMobEvent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Object r0 = r7.l2
            com.ss.android.ugc.gamora.editor.beauty.EditBeautyBuriedManager r0 = (com.ss.android.ugc.gamora.editor.beauty.EditBeautyBuriedManager) r0
            java.lang.Object r4 = r7.l0
            com.ss.android.ugc.aweme.beauty.ComposerBeauty r4 = (com.ss.android.ugc.aweme.beauty.ComposerBeauty) r4
            X.0mFb r0 = r0.LIZ
            if (r0 == 0) goto L68
            java.util.List r0 = r0.LJJIIJZLJL()
            if (r0 == 0) goto L68
            java.util.Iterator r6 = r0.iterator()
        L1d:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L68
            java.lang.Object r3 = r6.next()
            com.ss.android.ugc.aweme.tools.beauty.BeautyCategory r3 = (com.ss.android.ugc.aweme.tools.beauty.BeautyCategory) r3
            java.util.List r0 = r3.getBeautyList()
            java.util.Iterator r5 = r0.iterator()
        L31:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L1d
            java.lang.Object r2 = r5.next()
            com.ss.android.ugc.aweme.beauty.ComposerBeauty r2 = (com.ss.android.ugc.aweme.beauty.ComposerBeauty) r2
            boolean r0 = r2.isCollectionType()
            if (r0 == 0) goto L56
            java.util.List r1 = r2.getChildList()
            if (r1 == 0) goto L56
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto Le9
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Le9
        L56:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
            if (r0 == 0) goto L31
        L5c:
            com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse r0 = r3.getCategoryResponse()
            if (r0 == 0) goto L68
            java.lang.String r2 = r0.getName()
            if (r2 != 0) goto L6a
        L68:
            java.lang.String r2 = ""
        L6a:
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "video_edit_page"
            r8.appendParam(r1, r0)
            java.lang.String r0 = "tab_name"
            r8.appendParam(r0, r2)
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.beauty.ComposerBeauty r0 = (com.ss.android.ugc.aweme.beauty.ComposerBeauty) r0
            boolean r0 = X.C1393170mFU.LJFF(r0)
            java.lang.String r2 = "beautify_id_parent"
            java.lang.String r1 = "beautify_name_parent"
            if (r0 == 0) goto Lca
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.beauty.ComposerBeauty r0 = (com.ss.android.ugc.aweme.beauty.ComposerBeauty) r0
            java.lang.String r0 = r0.getParentName()
            r8.appendParam(r1, r0)
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.beauty.ComposerBeauty r0 = (com.ss.android.ugc.aweme.beauty.ComposerBeauty) r0
            java.lang.String r0 = r0.getParentId()
            r8.appendParam(r2, r0)
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.beauty.ComposerBeauty r0 = (com.ss.android.ugc.aweme.beauty.ComposerBeauty) r0
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
            java.lang.String r1 = r0.getName()
            java.lang.String r0 = "beautify_name_child"
            r8.appendParam(r0, r1)
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.beauty.ComposerBeauty r0 = (com.ss.android.ugc.aweme.beauty.ComposerBeauty) r0
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
            java.lang.String r1 = r0.getEffectId()
            java.lang.String r0 = "beautify_id_child"
            r8.appendParam(r0, r1)
        Lbc:
            int r0 = r7.i3
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "beautify_value"
            r8.appendParam(r0, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lca:
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.beauty.ComposerBeauty r0 = (com.ss.android.ugc.aweme.beauty.ComposerBeauty) r0
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
            java.lang.String r0 = r0.getName()
            r8.appendParam(r1, r0)
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.beauty.ComposerBeauty r0 = (com.ss.android.ugc.aweme.beauty.ComposerBeauty) r0
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
            java.lang.String r0 = r0.getEffectId()
            r8.appendParam(r2, r0)
            goto Lbc
        Le9:
            java.util.Iterator r1 = r1.iterator()
        Led:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L56
            java.lang.Object r0 = r1.next()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto Led
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS45S0301000_29.invoke$1(kotlin.jvm.internal.ALambdaS45S0301000_29, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S0301000_29(EditBeautyBuriedManager editBeautyBuriedManager, ComposerBeauty composerBeauty, ComposerBeauty composerBeauty2, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = editBeautyBuriedManager;
        this.l0 = composerBeauty;
        this.l1 = composerBeauty2;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S0301000_29(int i, MemoriesPlayerView memoriesPlayerView, FeedPlayerContext feedPlayerContext, Aweme aweme, int i2) {
        super(1);
        this.$t = i2;
        this.i3 = i;
        this.l2 = memoriesPlayerView;
        this.l0 = feedPlayerContext;
        this.l1 = aweme;
    }
}
