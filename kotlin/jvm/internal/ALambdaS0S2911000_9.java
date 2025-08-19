package kotlin.jvm.internal;

import X.C0UAS;
import X.C1G59;
import android.content.Intent;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraMobParams;
import com.ss.android.ugc.aweme.album.api.impl.AICreationLoraChosenResultImpl;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes2.dex */
public class ALambdaS0S2911000_9 extends Lambda implements Function0 {
    public final int $t;
    public int i12;
    public Object l10;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
    public Object l9;
    public String s0;
    public String s1;
    public boolean z11;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2911000_9 aLambdaS0S2911000_9) {
        C0UAS c0uas = C0UAS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tarot error, e = ");
        sb.append((Exception) aLambdaS0S2911000_9.l5);
        C1G59.LJII(c0uas, "AICreationLoraChosenResultImpl", StringBuilderCache.release(sb));
        ((AICreationLoraChosenResultImpl) aLambdaS0S2911000_9.l10).LJIIZILJ((Intent) aLambdaS0S2911000_9.l4, (List) aLambdaS0S2911000_9.l7, aLambdaS0S2911000_9.s0, (Effect) aLambdaS0S2911000_9.l6, aLambdaS0S2911000_9.z11, (List) aLambdaS0S2911000_9.l3, aLambdaS0S2911000_9.i12, (Parcelable) aLambdaS0S2911000_9.l2, (AICreationLoraMobParams) aLambdaS0S2911000_9.l8, (ShortVideoContext) aLambdaS0S2911000_9.l9, aLambdaS0S2911000_9.s1, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2911000_9 aLambdaS0S2911000_9) {
        if (((List) aLambdaS0S2911000_9.l8).size() == ((List) aLambdaS0S2911000_9.l6).size()) {
            C1G59.LJIILJJIL(C0UAS.LIZIZ, "AICreationLoraChosenResultImpl", "tarot success");
            ((AICreationLoraChosenResultImpl) aLambdaS0S2911000_9.l10).LJIIZILJ((Intent) aLambdaS0S2911000_9.l4, (List) aLambdaS0S2911000_9.l6, aLambdaS0S2911000_9.s0, (Effect) aLambdaS0S2911000_9.l5, aLambdaS0S2911000_9.z11, (List) aLambdaS0S2911000_9.l3, aLambdaS0S2911000_9.i12, (Parcelable) aLambdaS0S2911000_9.l2, (AICreationLoraMobParams) aLambdaS0S2911000_9.l7, (ShortVideoContext) aLambdaS0S2911000_9.l9, aLambdaS0S2911000_9.s1, (List) aLambdaS0S2911000_9.l8);
        } else {
            C0UAS c0uas = C0UAS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tarot failed, tarotPathList.size = ");
            sb.append(((List) aLambdaS0S2911000_9.l8).size());
            sb.append(", mediaModels.size = ");
            sb.append(((List) aLambdaS0S2911000_9.l6).size());
            C1G59.LJIILJJIL(c0uas, "AICreationLoraChosenResultImpl", StringBuilderCache.release(sb));
            ((AICreationLoraChosenResultImpl) aLambdaS0S2911000_9.l10).LJIIZILJ((Intent) aLambdaS0S2911000_9.l4, (List) aLambdaS0S2911000_9.l6, aLambdaS0S2911000_9.s0, (Effect) aLambdaS0S2911000_9.l5, aLambdaS0S2911000_9.z11, (List) aLambdaS0S2911000_9.l3, aLambdaS0S2911000_9.i12, (Parcelable) aLambdaS0S2911000_9.l2, (AICreationLoraMobParams) aLambdaS0S2911000_9.l7, (ShortVideoContext) aLambdaS0S2911000_9.l9, aLambdaS0S2911000_9.s1, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S2911000_9(Exception exc, Exception exc2, AICreationLoraChosenResultImpl aICreationLoraChosenResultImpl, Intent intent, List<? extends MediaModel> list, String str, Effect effect, boolean z, List<String> list2, int i, Parcelable parcelable, AICreationLoraMobParams aICreationLoraMobParams, ShortVideoContext shortVideoContext, String str2) {
        super(0);
        this.$t = str2;
        this.l5 = exc;
        this.l10 = exc2;
        this.l4 = aICreationLoraChosenResultImpl;
        this.l7 = intent;
        this.s0 = list;
        this.l6 = str;
        this.z11 = effect;
        this.l3 = z;
        this.i12 = list2;
        this.l2 = i;
        this.l8 = parcelable;
        this.l9 = aICreationLoraMobParams;
        this.s1 = shortVideoContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S2911000_9(List list, List<String> list2, List<? extends MediaModel> list3, AICreationLoraChosenResultImpl aICreationLoraChosenResultImpl, Intent intent, String str, Effect effect, boolean z, List<String> list4, int i, Parcelable parcelable, AICreationLoraMobParams aICreationLoraMobParams, ShortVideoContext shortVideoContext, String str2) {
        super(0);
        this.$t = str2;
        this.l8 = list;
        this.l6 = list2;
        this.l10 = list3;
        this.l4 = aICreationLoraChosenResultImpl;
        this.s0 = intent;
        this.l5 = str;
        this.z11 = effect;
        this.l3 = z;
        this.i12 = list4;
        this.l2 = i;
        this.l7 = parcelable;
        this.l9 = aICreationLoraMobParams;
        this.s1 = shortVideoContext;
    }
}
