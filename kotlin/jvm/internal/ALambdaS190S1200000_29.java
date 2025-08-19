package kotlin.jvm.internal;

import X.C1388880m8Z;
import X.C706280RgN;
import X.InterfaceC1357850lKW;
import com.ss.android.ugc.aweme.memories.component.data.MemoriesDataComponent;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.MemoryType;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.sticker.utils.StickerBindMusicKeva;
import com.ss.android.ugc.dynamic.commerce.core.DynamicRecordContext;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes24.dex */
public class ALambdaS190S1200000_29 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS190S1200000_29 aLambdaS190S1200000_29, Object obj, Object obj2) {
        InterfaceC1357850lKW music = (InterfaceC1357850lKW) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(music, "music");
        if (str != null) {
            DynamicRecordContext dynamicRecordContext = (DynamicRecordContext) aLambdaS190S1200000_29.l2;
            String str2 = aLambdaS190S1200000_29.s0;
            dynamicRecordContext.c = music.getMusicId();
            StickerBindMusicKeva.LIZ(str2, str);
        }
        C1388880m8Z.LIZJ((C706280RgN) aLambdaS190S1200000_29.l1, 100, 0, 0, "success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS190S1200000_29 aLambdaS190S1200000_29, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        ((Function1) aLambdaS190S1200000_29.l1).invoke(Boolean.valueOf(zBooleanValue));
        if (zBooleanValue) {
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().dataService().addMemoryTypes(CollectionsKt__CollectionsJVMKt.listOf(MemoryType.LOCAL));
            ((MemoriesDataComponent) aLambdaS190S1200000_29.l2).d.setValue(Unit.INSTANCE);
        }
        if (zBooleanValue2) {
            LaunchConfig launchConfigU0 = ((MemoriesDataComponent) aLambdaS190S1200000_29.l2).u0();
            String str = aLambdaS190S1200000_29.s0;
            MemoriesPlayerMob.LJJIIZI(((MemoriesDataComponent) aLambdaS190S1200000_29.l2).u0());
            MemoriesPlayerMob.LJI(zBooleanValue, str, launchConfigU0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS190S1200000_29(Function1 function1, Function1<? super Boolean, Unit> function12, MemoriesDataComponent memoriesDataComponent, String str) {
        super(2);
        this.$t = str;
        this.l1 = function1;
        this.l2 = function12;
        this.s0 = memoriesDataComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS190S1200000_29(C706280RgN c706280RgN, DynamicRecordContext dynamicRecordContext, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = c706280RgN;
        this.l2 = dynamicRecordContext;
        this.s0 = str;
    }
}
