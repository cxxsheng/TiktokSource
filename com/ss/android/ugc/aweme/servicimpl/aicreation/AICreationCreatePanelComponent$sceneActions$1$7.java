package com.ss.android.ugc.aweme.servicimpl.aicreation;

import X.C0GL0;
import X.C0GRG;
import X.C0GV3;
import X.C2274291DtI;
import X.C421110GWk;
import X.C422030GZy;
import X.C567970M9g;
import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.AICreationPreloadSwitch;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCEffectAlbumActivityJumper;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public /* synthetic */ class AICreationCreatePanelComponent$sceneActions$1$7 extends FunctionReferenceImpl implements Function1<C0GV3, Unit> {
    public AICreationCreatePanelComponent$sceneActions$1$7(Object obj) {
        super(1, obj, AICreationCreatePanelComponent.class, "clickFinish", "clickFinish(Lcom/ss/android/ugc/aweme/servicimpl/aicreation/model/ArtStyleEffectWrapper$ArtStyleEffect;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0GV3 c0gv3) {
        invoke2(c0gv3);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0GV3 p0) {
        String aigcCreateWay;
        boolean z;
        Intrinsics.checkNotNullParameter(p0, "p0");
        AICreationCreatePanelComponent aICreationCreatePanelComponent = (AICreationCreatePanelComponent) this.receiver;
        aICreationCreatePanelComponent.getClass();
        String str = aICreationCreatePanelComponent.z0().LIZIZ;
        String str2 = aICreationCreatePanelComponent.z0().LIZJ;
        List<C421110GWk> list = aICreationCreatePanelComponent.getState().LIZJ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C421110GWk) it.next()).LIZIZ);
        }
        AIGCMobData aIGCMobData = null;
        AIGCMobUtils.LJJJIL(str, str2, arrayList, p0.LIZ.getEffect_id(), null, null, null, null, null, null, null, null);
        if (Intrinsics.areEqual(aICreationCreatePanelComponent.z0().LIZ, "video_edit_page_tray")) {
            Activity activityLJ = C2274291DtI.LJ(aICreationCreatePanelComponent);
            Intent intent = new Intent();
            Effect effect = p0.LIZ;
            Intrinsics.checkNotNull(effect, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("ai_creation_create_effect", (Parcelable) effect);
            List<C421110GWk> list2 = aICreationCreatePanelComponent.getState().LIZJ;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((C421110GWk) it2.next()).LIZIZ);
            }
            intent.putStringArrayListExtra("ai_creation_create_keywords", C567970M9g.LIZ(arrayList2));
            intent.putExtra("aigc_create_way", aICreationCreatePanelComponent.z0().LIZJ);
            activityLJ.setResult(101, intent);
            C2274291DtI.LJ(aICreationCreatePanelComponent).finish();
            return;
        }
        Effect effect2 = new Effect(p0.LIZ);
        if (AICreationPreloadSwitch.LIZ()) {
            ThreadExtensionKt.LIZIZ(new ALambdaS840S0100000_9(effect2, 95));
        }
        AIGCMobUtils.LJJLIL(aICreationCreatePanelComponent.z0().LIZ, aICreationCreatePanelComponent.z0().LIZIZ, effect2, p0.LIZ.getEffect_id());
        AICreationRetryContext aICreationRetryContext = aICreationCreatePanelComponent.u0().LJIIIIZZ;
        Activity activityLJ2 = C2274291DtI.LJ(aICreationCreatePanelComponent);
        String effect_id = p0.LIZ.getEffect_id();
        List<C421110GWk> list3 = aICreationCreatePanelComponent.getState().LIZJ;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it3 = list3.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((C421110GWk) it3.next()).LIZIZ);
        }
        if (aICreationRetryContext == null || (aigcCreateWay = aICreationRetryContext.getAigcCreateWay()) == null) {
            aigcCreateWay = aICreationCreatePanelComponent.z0().LIZJ;
        }
        String str3 = aICreationCreatePanelComponent.z0().LJIIJ;
        if (str3 != null && str3.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String string = null;
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prop_inspiration_");
            sb.append(aICreationCreatePanelComponent.z0().LJIIJ);
            aIGCMobData = new AIGCMobData(null, StringBuilderCache.release(sb), null, "inspiration", null);
        }
        C0GL0 c0gl0LIZ = C0GRG.LIZ(activityLJ2, (ShortVideoContext) aICreationCreatePanelComponent.k.getValue(aICreationCreatePanelComponent, AICreationCreatePanelComponent.o[6]), effect2, effect_id, arrayList3, null, aigcCreateWay, aIGCMobData, null, aICreationRetryContext, "aicreation_record_enter_from_create", 800);
        String str4 = aICreationCreatePanelComponent.z0().LIZIZ;
        String str5 = aICreationCreatePanelComponent.z0().LIZLLL;
        Integer num = aICreationCreatePanelComponent.u0().LIZJ;
        if (num != null) {
            string = num.toString();
        }
        new AIGCEffectAlbumActivityJumper(c0gl0LIZ, new C422030GZy("aige_edit_page", str4, str5, string, aICreationCreatePanelComponent.z0().LJ, aICreationCreatePanelComponent.u0().LIZLLL, aICreationCreatePanelComponent.u0().LJ, aICreationCreatePanelComponent.z0().LJFF, aICreationCreatePanelComponent.u0().LJII, 1536)).LIZ();
    }
}
