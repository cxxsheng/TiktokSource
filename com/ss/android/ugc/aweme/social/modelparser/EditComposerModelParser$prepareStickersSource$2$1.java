package com.ss.android.ugc.aweme.social.modelparser;

import X.AnonymousClass0108;
import X.C0G2Z;
import X.C0G9A;
import X.C0G9C;
import X.C0G9D;
import X.C0GU1;
import X.C0LA6;
import com.ss.android.ugc.aweme.social.music.MusicVideoEditGenerator;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$prepareStickersSource$2$1", f = "EditComposerModelParser.kt", i = {}, l = {222}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EditComposerModelParser$prepareStickersSource$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<Unit> $continuation;
    public final /* synthetic */ C0GU1 $effectPlatform;
    public final /* synthetic */ Map<String, Effect> $lyricFontMap;
    public final /* synthetic */ C0LA6 $stickersConfigWrapper;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ EditComposerModelParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditComposerModelParser$prepareStickersSource$2$1(C0LA6 c0la6, Continuation<? super Unit> continuation, C0GU1 c0gu1, EditComposerModelParser editComposerModelParser, Map<String, Effect> map, Continuation<? super EditComposerModelParser$prepareStickersSource$2$1> continuation2) {
        super(2, continuation2);
        this.$stickersConfigWrapper = c0la6;
        this.$continuation = continuation;
        this.$effectPlatform = c0gu1;
        this.this$0 = editComposerModelParser;
        this.$lyricFontMap = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EditComposerModelParser$prepareStickersSource$2$1 editComposerModelParser$prepareStickersSource$2$1 = new EditComposerModelParser$prepareStickersSource$2$1(this.$stickersConfigWrapper, this.$continuation, this.$effectPlatform, this.this$0, this.$lyricFontMap, continuation);
        editComposerModelParser$prepareStickersSource$2$1.L$0 = obj;
        return editComposerModelParser$prepareStickersSource$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<C0G9C> list;
        List<C0G9D> list2;
        List<C0G9A> list3;
        List<C0G9D> list4;
        Object next;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String extra = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ArrayList arrayList = new ArrayList();
            C0LA6 c0la6 = this.$stickersConfigWrapper;
            if (c0la6 != null && (list3 = c0la6.LIZ) != null) {
                C0GU1 c0gu1 = this.$effectPlatform;
                Iterator<T> it = list3.iterator();
                while (it.hasNext()) {
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new EditComposerModelParser$prepareStickersSource$2$1$1$1(c0gu1, (C0G9A) it.next(), null), 3, null));
                }
            }
            C0LA6 c0la62 = this.$stickersConfigWrapper;
            if (c0la62 != null && (list2 = c0la62.LIZIZ) != null) {
                C0GU1 c0gu12 = this.$effectPlatform;
                EditComposerModelParser editComposerModelParser = this.this$0;
                Map<String, Effect> map = this.$lyricFontMap;
                for (C0G9D c0g9d : list2) {
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new EditComposerModelParser$prepareStickersSource$2$1$2$1(c0gu12, c0g9d, null), 3, null));
                    if (Intrinsics.areEqual(c0g9d.LJI.getEffectIdentifer(), AnonymousClass0108.LIZ())) {
                        arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new EditComposerModelParser$prepareStickersSource$2$1$2$2(editComposerModelParser, c0gu12, map, null), 3, null));
                    }
                }
            }
            C0LA6 c0la63 = this.$stickersConfigWrapper;
            if (c0la63 != null && (list = c0la63.LJI) != null) {
                EditComposerModelParser editComposerModelParser2 = this.this$0;
                for (C0G9C c0g9c : list) {
                    if (c0g9c.LIZIZ == null && c0g9c.LIZ.getPoiId().length() > 0) {
                        arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new EditComposerModelParser$prepareStickersSource$2$1$3$1(editComposerModelParser2, c0g9c, null), 3, null));
                    }
                }
            }
            this.label = 1;
            if (AwaitKt.awaitAll(arrayList, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C0LA6 c0la64 = this.$stickersConfigWrapper;
        if (c0la64 != null && (list4 = c0la64.LIZIZ) != null) {
            Iterator<T> it2 = list4.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (Intrinsics.areEqual(((C0G9D) next).LJI.getEffectIdentifer(), AnonymousClass0108.LIZ())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C0G9D c0g9d2 = (C0G9D) next;
            if (c0g9d2 != null) {
                Map<String, Effect> map2 = this.$lyricFontMap;
                String str = MusicVideoEditGenerator.LJIIIZ;
                Effect effect = c0g9d2.LIZ;
                if (effect != null) {
                    extra = effect.getExtra();
                }
                Effect effect2 = map2.get(C0G2Z.LIZ(extra));
                if (effect2 != null) {
                    String unzipPath = effect2.getUnzipPath();
                    if (unzipPath == null) {
                        unzipPath = "";
                    }
                    c0g9d2.LJIIJJI = unzipPath;
                }
            }
        }
        Continuation<Unit> continuation = this.$continuation;
        Unit unit = Unit.INSTANCE;
        Result.m1866constructorimpl(unit);
        continuation.resumeWith(unit);
        return unit;
    }
}
