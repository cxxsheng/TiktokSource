package kotlin.jvm.internal;

import X.C0GJP;
import android.content.Context;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.composer.camera.CameraComposerDsl;
import com.ss.android.ugc.aweme.services.composer.editor.AICreationComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraSyncJumper;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS2S3300000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S3300000_9 aLambdaS2S3300000_9, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.mode(new ALambdaS3S3200000_9(aLambdaS2S3300000_9.s1, (User) aLambdaS2S3300000_9.l5, aLambdaS2S3300000_9.s0, aLambdaS2S3300000_9.s2, (Context) aLambdaS2S3300000_9.l3, 0));
        camera.effect(new ALambdaS896S0100000_12((CommentRoot) aLambdaS2S3300000_9.l4, (CommentRoot<?>) 171));
        camera.feature(AFLambdaS362S0000000_9.get$arr$(84));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S3300000_9 aLambdaS2S3300000_9, Object obj) {
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        pack.clip(new ALambdaS135S1100000_9(aLambdaS2S3300000_9.s1, (TEImageFactory.ImageInfo) aLambdaS2S3300000_9.l4, 32));
        pack.setType(InfiniPackMode.SINGLE_IMAGE);
        pack.aiCreationComposer(new ALambdaS3S3200000_9((Effect) aLambdaS2S3300000_9.l3, aLambdaS2S3300000_9.s2, (AIGCLoraSyncJumper) aLambdaS2S3300000_9.l5, aLambdaS2S3300000_9.s1, aLambdaS2S3300000_9.s0, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S3300000_9 aLambdaS2S3300000_9, Object obj) {
        AICreationComposer aiCreationComposer = (AICreationComposer) obj;
        Intrinsics.checkNotNullParameter(aiCreationComposer, "$this$aiCreationComposer");
        aiCreationComposer.setAiCreationModel(new AICreationModel(false, null, "", CollectionsKt__CollectionsKt.emptyList(), null, aLambdaS2S3300000_9.s1, null, null, null, null, new AIGCMobData(null, null, null, aLambdaS2S3300000_9.s0, null), null, (List) aLambdaS2S3300000_9.l5, aLambdaS2S3300000_9.s2, (Map) aLambdaS2S3300000_9.l4, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, (Effect) aLambdaS2S3300000_9.l3, "async", C0GJP.LIZLLL(), null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S3300000_9(String str, String str2, String str3, List<String> list, String str4, Map<String, String> map, Effect effect) {
        super(1);
        this.$t = effect;
        this.s0 = str;
        this.s1 = str2;
        this.l5 = str3;
        this.s2 = list;
        this.l4 = str4;
        this.l3 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S3300000_9(String str, TEImageFactory.ImageInfo imageInfo, Effect effect, String str2, AIGCLoraSyncJumper aIGCLoraSyncJumper, String str3, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.l4 = imageInfo;
        this.l3 = effect;
        this.s2 = str2;
        this.l5 = aIGCLoraSyncJumper;
        this.s0 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S3300000_9(String str, String str2, User user, String str3, String str4, Context context, CommentRoot<?> commentRoot) {
        super(1);
        this.$t = commentRoot;
        this.s1 = str;
        this.l5 = str2;
        this.s0 = user;
        this.s2 = str3;
        this.l3 = str4;
        this.l4 = context;
    }
}
