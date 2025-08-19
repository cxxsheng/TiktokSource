package kotlin.jvm.internal;

import X.C0G7B;
import X.C0GOW;
import X.C1339120kqJ;
import X.C1G59;
import X.C2268221DjV;
import X.C418110GKw;
import X.C418950GOc;
import X.C425010Gem;
import X.InterfaceC679930Qey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.IAIGCMobService;
import com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult;
import com.ss.android.ugc.aweme.port.in.common.DetectError;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes2.dex */
public class ALambdaS16S1500000_9 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S1500000_9 aLambdaS16S1500000_9) {
        int i;
        Object objCreateFailure;
        boolean z;
        String msg;
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startLocalCheck: real check, e = ");
        sb.append((Exception) aLambdaS16S1500000_9.l3);
        sb.append(", errorCode = ");
        sb.append(((DetectError) aLambdaS16S1500000_9.l2).getCode());
        C1G59.LJII(c418110GKw, "AICreationLoraReferenceImageChecker", StringBuilderCache.release(sb));
        if (((InterfaceC679930Qey) aLambdaS16S1500000_9.l5).isShowing()) {
            ((InterfaceC679930Qey) aLambdaS16S1500000_9.l5).dismiss();
            ((InterfaceC679930Qey) aLambdaS16S1500000_9.l5).T1(0);
        }
        IAIGCMobService iAIGCMobServiceLJJLIIIJJIZ = C2268221DjV.LIZ().LJJLIIIJJIZ();
        long jCurrentTimeMillis = System.currentTimeMillis() - C418950GOc.LIZ;
        int size = ((List) aLambdaS16S1500000_9.l4).size();
        List list = (List) aLambdaS16S1500000_9.l4;
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            Iterator it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                try {
                    if (!FileUtils.LIZJ((String) it.next())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objCreateFailure = Boolean.valueOf(z);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aic.lor.AICreationLoraReferenceImageChecker$checkImages$1$onFailed$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    objCreateFailure = Boolean.TRUE;
                }
                if (((Boolean) objCreateFailure).booleanValue() && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        Integer numValueOf = Integer.valueOf(((DetectError) aLambdaS16S1500000_9.l2).getCode());
        String str = aLambdaS16S1500000_9.s0;
        DetectError detectError = (DetectError) aLambdaS16S1500000_9.l2;
        if (detectError != null) {
            msg = detectError.getMsg();
        } else {
            msg = null;
        }
        iAIGCMobServiceLJJLIIIJJIZ.LJIIIIZZ(false, jCurrentTimeMillis, numValueOf, size, 0, i, str, false, "original_image", msg);
        ((C0GOW) aLambdaS16S1500000_9.l1).onError((Exception) aLambdaS16S1500000_9.l3, Integer.valueOf(((DetectError) aLambdaS16S1500000_9.l2).getCode()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S1500000_9 aLambdaS16S1500000_9) {
        int i;
        Object objCreateFailure;
        boolean z;
        String message;
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startLocalCheck: real check, e = ");
        sb.append((Exception) aLambdaS16S1500000_9.l2);
        sb.append(", errorCode = ");
        sb.append((Integer) aLambdaS16S1500000_9.l3);
        C1G59.LJII(c418110GKw, "AICreationLoraReferenceImageChecker", StringBuilderCache.release(sb));
        if (((InterfaceC679930Qey) aLambdaS16S1500000_9.l5).isShowing()) {
            ((InterfaceC679930Qey) aLambdaS16S1500000_9.l5).dismiss();
            ((InterfaceC679930Qey) aLambdaS16S1500000_9.l5).T1(0);
        }
        IAIGCMobService iAIGCMobServiceLJJLIIIJJIZ = C2268221DjV.LIZ().LJJLIIIJJIZ();
        long jCurrentTimeMillis = System.currentTimeMillis() - C418950GOc.LIZ;
        int size = ((List) aLambdaS16S1500000_9.l4).size();
        List list = (List) aLambdaS16S1500000_9.l4;
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            Iterator it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                try {
                    if (!FileUtils.LIZJ((String) it.next())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objCreateFailure = Boolean.valueOf(z);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aic.lor.AICreationLoraReferenceImageChecker$checkImages$realCheckListener$1$onError$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    objCreateFailure = Boolean.TRUE;
                }
                if (((Boolean) objCreateFailure).booleanValue() && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        Integer num = (Integer) aLambdaS16S1500000_9.l3;
        String str = aLambdaS16S1500000_9.s0;
        Exception exc = (Exception) aLambdaS16S1500000_9.l2;
        if (exc != null) {
            message = exc.getMessage();
        } else {
            message = null;
        }
        iAIGCMobServiceLJJLIIIJJIZ.LJIIIIZZ(false, jCurrentTimeMillis, num, size, 0, i, str, false, "reference_image", message);
        ((C0GOW) aLambdaS16S1500000_9.l1).onError((Exception) aLambdaS16S1500000_9.l2, (Integer) aLambdaS16S1500000_9.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS16S1500000_9 aLambdaS16S1500000_9) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = ((EffectListResponse) aLambdaS16S1500000_9.l4).getData().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS16S1500000_9.s0);
        sb.append(": ext = getData:");
        ToolsLogUtil.d(c1339120kqJ, StringBuilderCache.release(sb));
        ((C0G7B) aLambdaS16S1500000_9.l5).LIZJ.LJJIJIIJIL().LIZ().LIZ("", arrayList);
        String str = aLambdaS16S1500000_9.s0;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Effect effect = (Effect) it2.next();
            C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(": effectId:");
            sb2.append(effect.getId());
            sb2.append(" effectName:");
            sb2.append(effect.getName());
            sb2.append(" type:");
            sb2.append(C425010Gem.LIZJ(effect));
            ToolsLogUtil.d(c1339120kqJ2, StringBuilderCache.release(sb2));
        }
        int i = ((C0G7B) aLambdaS16S1500000_9.l5).LIZLLL;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    C0G7B.LIZIZ("recent_used", arrayList);
                }
            } else {
                C0G7B.LIZIZ("recent_liked", arrayList);
            }
        } else {
            C0G7B.LIZIZ("recent_looked", arrayList);
        }
        int i2 = ((C0G7B) aLambdaS16S1500000_9.l5).LIZLLL;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    ((List) aLambdaS16S1500000_9.l3).add(C425010Gem.LIZ("user_used_sticker_title"));
                }
            } else {
                ((List) aLambdaS16S1500000_9.l3).add(C425010Gem.LIZ("user_like_sticker_title"));
            }
        } else {
            ((List) aLambdaS16S1500000_9.l3).add(C425010Gem.LIZ("user_video_play_sticker_title"));
        }
        C1339120kqJ c1339120kqJ3 = C1339120kqJ.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(aLambdaS16S1500000_9.s0);
        sb3.append(": exteffects:");
        ToolsLogUtil.d(c1339120kqJ3, StringBuilderCache.release(sb3));
        List<Effect> list = (List) aLambdaS16S1500000_9.l3;
        String str2 = aLambdaS16S1500000_9.s0;
        for (Effect effect2 : list) {
            C1339120kqJ c1339120kqJ4 = C1339120kqJ.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str2);
            sb4.append(": effectId:");
            sb4.append(effect2.getId());
            sb4.append(" effectName:");
            sb4.append(effect2.getName());
            sb4.append(" type:");
            sb4.append(C425010Gem.LIZJ(effect2));
            ToolsLogUtil.d(c1339120kqJ4, StringBuilderCache.release(sb4));
        }
        ((List) aLambdaS16S1500000_9.l3).addAll(arrayList);
        ((List) aLambdaS16S1500000_9.l2).addAll(((EffectListResponse) aLambdaS16S1500000_9.l4).getCollection());
        return Boolean.valueOf(((List) aLambdaS16S1500000_9.l1).addAll(((EffectListResponse) aLambdaS16S1500000_9.l4).getBindEffects()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS16S1500000_9 aLambdaS16S1500000_9) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = ((CategoryEffectModel) aLambdaS16S1500000_9.l4).getEffects().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS16S1500000_9.s0);
        sb.append(": origin = getEffects:");
        ToolsLogUtil.d(c1339120kqJ, StringBuilderCache.release(sb));
        String str = aLambdaS16S1500000_9.s0;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Effect effect = (Effect) it2.next();
            C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(": effectId:");
            sb2.append(effect.getId());
            sb2.append(" effectName:");
            sb2.append(effect.getName());
            sb2.append(" type:");
            sb2.append(C425010Gem.LIZJ(effect));
            ToolsLogUtil.d(c1339120kqJ2, StringBuilderCache.release(sb2));
        }
        String str2 = ((C0G7B) aLambdaS16S1500000_9.l5).LJFF;
        String str3 = null;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCategoryKey");
            str2 = null;
        }
        if (Intrinsics.areEqual(str2, "sticker_category:favorite")) {
            ((C0G7B) aLambdaS16S1500000_9.l5).getClass();
            C0G7B.LIZIZ("my_collection", arrayList);
        }
        List list = (List) aLambdaS16S1500000_9.l3;
        if (list != null && !list.isEmpty()) {
            String str4 = ((C0G7B) aLambdaS16S1500000_9.l5).LJFF;
            if (str4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCategoryKey");
            } else {
                str3 = str4;
            }
            if (Intrinsics.areEqual(str3, "sticker_category:favorite")) {
                ((List) aLambdaS16S1500000_9.l3).add(C425010Gem.LIZ("favorite_sticker_title"));
            }
        }
        C1339120kqJ c1339120kqJ3 = C1339120kqJ.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(aLambdaS16S1500000_9.s0);
        sb3.append(": categoryStickerList:");
        ToolsLogUtil.d(c1339120kqJ3, StringBuilderCache.release(sb3));
        List<Effect> list2 = (List) aLambdaS16S1500000_9.l3;
        String str5 = aLambdaS16S1500000_9.s0;
        for (Effect effect2 : list2) {
            C1339120kqJ c1339120kqJ4 = C1339120kqJ.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str5);
            sb4.append(": effectId:");
            sb4.append(effect2.getId());
            sb4.append(" effectName:");
            sb4.append(effect2.getName());
            sb4.append(" type:");
            sb4.append(C425010Gem.LIZJ(effect2));
            ToolsLogUtil.d(c1339120kqJ4, StringBuilderCache.release(sb4));
        }
        ((List) aLambdaS16S1500000_9.l3).addAll(arrayList);
        ((List) aLambdaS16S1500000_9.l2).addAll(((CategoryEffectModel) aLambdaS16S1500000_9.l4).getCollectEffects());
        return Boolean.valueOf(((List) aLambdaS16S1500000_9.l1).addAll(((CategoryEffectModel) aLambdaS16S1500000_9.l4).getBindEffects()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS16S1500000_9(CategoryEffectModel categoryEffectModel, CategoryEffectModel categoryEffectModel2, String str, C0G7B c0g7b, List<Effect> list, List<Effect> list2, List<Effect> list3) {
        super(0);
        this.$t = list3;
        this.l4 = categoryEffectModel;
        this.s0 = categoryEffectModel2;
        this.l5 = str;
        this.l3 = c0g7b;
        this.l2 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS16S1500000_9(Exception exc, Exception exc2, DetectError detectError, InterfaceC679930Qey interfaceC679930Qey, List<String> list, String str, C0GOW<List<AICreationCheckResult>> c0gow) {
        super(0);
        this.$t = c0gow;
        this.l3 = exc;
        this.l2 = exc2;
        this.l5 = detectError;
        this.l4 = interfaceC679930Qey;
        this.s0 = list;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS16S1500000_9(EffectListResponse effectListResponse, EffectListResponse effectListResponse2, String str, C0G7B c0g7b, List<Effect> list, List<Effect> list2, List<Effect> list3) {
        super(0);
        this.$t = list3;
        this.l4 = effectListResponse;
        this.s0 = effectListResponse2;
        this.l5 = str;
        this.l3 = c0g7b;
        this.l2 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS16S1500000_9(Exception exc, Exception exc2, Integer num, InterfaceC679930Qey interfaceC679930Qey, List<String> list, String str, C0GOW<List<AICreationCheckResult>> c0gow) {
        super(0);
        this.$t = c0gow;
        this.l2 = exc;
        this.l3 = exc2;
        this.l5 = num;
        this.l4 = interfaceC679930Qey;
        this.s0 = list;
        this.l1 = str;
    }
}
