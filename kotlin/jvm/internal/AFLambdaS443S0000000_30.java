package kotlin.jvm.internal;

import X.AbstractC1432160nGN;
import X.AbstractC1436640nNb;
import X.AbstractC1437180nOT;
import X.AbstractC1437200nOV;
import X.AbstractC1456330ntM;
import X.C1441220nUz;
import X.C1478270oSk;
import X.C1478280oSl;
import X.C1558305wg;
import X.C289910BHu;
import X.InterfaceC1432320nGd;
import X.InterfaceC1455860nsb;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.annie.service.bridge.JSBridgeService;
import com.bytedance.android.live.broadcast.model.AudioInteractMode;
import com.bytedance.android.live.broadcastgame.xplay.XplayCompositeTask;
import com.bytedance.android.live.broadcastgame.xplay.XplayCompositeTaskBuilderScopeImpl;
import com.bytedance.android.live.browser.jsbridge.protobuf.ExternalProtobufMessageDefinitions;
import com.bytedance.android.live.browser.jsbridge.protobuf.ExternalProtobufShrinkConfigs;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import io.reactivex.Completable;
import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class AFLambdaS443S0000000_30 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(21);
    public final int $t;

    public static AFLambdaS443S0000000_30 get$arr$(int i) {
        AFLambdaS443S0000000_30 aFLambdaS443S0000000_30 = (AFLambdaS443S0000000_30) arr$.get(i);
        if (aFLambdaS443S0000000_30 != null) {
            return aFLambdaS443S0000000_30;
        }
        arr$.compareAndSet(i, null, new AFLambdaS443S0000000_30(i));
        return (AFLambdaS443S0000000_30) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS443S0000000_30(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS443S0000000_30 aFLambdaS443S0000000_30, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((AbstractC1436640nNb) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((Sticker) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS443S0000000_30 aFLambdaS443S0000000_30, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((AbstractC1437180nOT) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((Sticker) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS443S0000000_30 aFLambdaS443S0000000_30, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((AbstractC1437180nOT) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((Sticker) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS443S0000000_30 aFLambdaS443S0000000_30, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((AbstractC1437200nOV) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((Sticker) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS443S0000000_30 aFLambdaS443S0000000_30, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((AbstractC1432160nGN) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((Sticker) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS443S0000000_30 aFLambdaS443S0000000_30, Object obj, Object obj2) {
        InterfaceC1432320nGd.LJJJJJL.LIZJ(LiveEffectContextFactoryDelegate$Type.DEFAULT, (String) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS443S0000000_30 aFLambdaS443S0000000_30, Object obj, Object obj2) {
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter((C1441220nUz) obj, "<unused var>");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS443S0000000_30 aFLambdaS443S0000000_30, Object obj, Object data) {
        String name = (String) obj;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        JSBridgeService.INSTANCE.sendEventToAllJsBridges(name, data);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS443S0000000_30 aFLambdaS443S0000000_30, Object obj, Object obj2) {
        String channel = (String) obj;
        BufferedReader reader = (BufferedReader) obj2;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(reader, "reader");
        return new ExternalProtobufShrinkConfigs(reader);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS443S0000000_30 aFLambdaS443S0000000_30, Object obj, Object obj2) {
        C1478270oSk XplayCompositeTaskBuilderScopeImpl = (C1478270oSk) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(XplayCompositeTaskBuilderScopeImpl, "$this$XplayCompositeTaskBuilderScopeImpl");
        Intrinsics.checkNotNullParameter(it, "it");
        XplayCompositeTaskBuilderScopeImpl.getClass();
        return new C1478280oSl(new ALambdaS967S0100000_30(XplayCompositeTaskBuilderScopeImpl, 99), it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS443S0000000_30 aFLambdaS443S0000000_30, Object obj, Object obj2) {
        DataCenter dc = (DataCenter) obj;
        InterfaceC1455860nsb vm = (InterfaceC1455860nsb) obj2;
        Intrinsics.checkNotNullParameter(dc, "dc");
        Intrinsics.checkNotNullParameter(vm, "vm");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS443S0000000_30 aFLambdaS443S0000000_30, Object obj, Object obj2) {
        AudioInteractMode newMode = (AudioInteractMode) obj2;
        Intrinsics.checkNotNullParameter((AudioInteractMode) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(newMode, "newMode");
        PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_PREVIEW_LAST_AUDIO_INTERACT_MODE;
        Integer numValueOf = Integer.valueOf(newMode.getId());
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, numValueOf);
        return newMode;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS443S0000000_30 aFLambdaS443S0000000_30, Object obj, Object obj2) {
        XplayCompositeTaskBuilderScopeImpl XplayCompositeTaskBuilderScopeImpl = (XplayCompositeTaskBuilderScopeImpl) obj;
        final List it = (List) obj2;
        Intrinsics.checkNotNullParameter(XplayCompositeTaskBuilderScopeImpl, "$this$XplayCompositeTaskBuilderScopeImpl");
        Intrinsics.checkNotNullParameter(it, "it");
        XplayCompositeTaskBuilderScopeImpl.getClass();
        final ALambdaS967S0100000_30 aLambdaS967S0100000_30 = new ALambdaS967S0100000_30(XplayCompositeTaskBuilderScopeImpl, 69);
        return new XplayCompositeTask(aLambdaS967S0100000_30, it) { // from class: X.0oMH
            public final String LIZJ;

            @Override // X.InterfaceC1467600oBX
            public final String getName() {
                return this.LIZJ;
            }

            @Override // com.bytedance.android.live.broadcastgame.xplay.XplayCompositeTask
            public final Completable LIZIZ(Collection<? extends InterfaceC1467590oBW> components) {
                Intrinsics.checkNotNullParameter(components, "components");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(components, 10));
                Iterator<? extends InterfaceC1467590oBW> it2 = components.iterator();
                while (it2.hasNext()) {
                    arrayList.add(it2.next().LIZ());
                }
                Completable completableConcat = Completable.concat(arrayList);
                Intrinsics.checkNotNullExpressionValue(completableConcat, "concat(...)");
                return completableConcat;
            }

            {
                Intrinsics.checkNotNullParameter(it, "tasks");
                this.LIZJ = "root";
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS443S0000000_30 aFLambdaS443S0000000_30, Object obj, Object obj2) {
        String channel = (String) obj;
        BufferedReader reader = (BufferedReader) obj2;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(reader, "reader");
        return new ExternalProtobufMessageDefinitions(reader);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS443S0000000_30 aFLambdaS443S0000000_30, Object obj, Object obj2) {
        String channel = (String) obj;
        BufferedReader reader = (BufferedReader) obj2;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(reader, "reader");
        JsonObject asJsonObject = new JsonParser().parse(reader).getAsJsonObject();
        Intrinsics.checkNotNullExpressionValue(asJsonObject, "JsonParser().parse(reader).asJsonObject");
        return new com.bytedance.android.annie.protobuf.ExternalProtobufMessageDefinitions(channel, asJsonObject);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS443S0000000_30 aFLambdaS443S0000000_30, Object obj, Object obj2) {
        boolean z;
        C1558305wg a = (C1558305wg) obj;
        C1558305wg b = (C1558305wg) obj2;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (a.LIZ == b.LIZ && a.LIZIZ == b.LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS443S0000000_30 aFLambdaS443S0000000_30, Object obj, Object obj2) {
        boolean z;
        C1558305wg a = (C1558305wg) obj;
        C1558305wg b = (C1558305wg) obj2;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (a.LIZ == b.LIZ && a.LIZIZ == b.LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS443S0000000_30 aFLambdaS443S0000000_30, Object obj, Object obj2) {
        String channel = (String) obj;
        BufferedReader reader = (BufferedReader) obj2;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(reader, "reader");
        JsonObject asJsonObject = new JsonParser().parse(reader).getAsJsonObject();
        Intrinsics.checkNotNullExpressionValue(asJsonObject, "JsonParser().parse(reader).asJsonObject");
        return new com.bytedance.android.annie.protobuf.ExternalProtobufShrinkConfigs(channel, asJsonObject);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS443S0000000_30 aFLambdaS443S0000000_30, Object obj, Object obj2) {
        int level;
        int level2;
        AbstractC1456330ntM abstractC1456330ntM = (AbstractC1456330ntM) obj;
        AbstractC1456330ntM abstractC1456330ntM2 = (AbstractC1456330ntM) obj2;
        if (abstractC1456330ntM.LJFF().getLevel() == abstractC1456330ntM2.LJFF().getLevel()) {
            level = abstractC1456330ntM.LJFF().getPriority();
            level2 = abstractC1456330ntM2.LJFF().getPriority();
        } else {
            level = abstractC1456330ntM.LJFF().getLevel();
            level2 = abstractC1456330ntM2.LJFF().getLevel();
        }
        return Integer.valueOf(level - level2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS443S0000000_30 aFLambdaS443S0000000_30, Object obj, Object obj2) {
        boolean z;
        C1558305wg a = (C1558305wg) obj;
        C1558305wg b = (C1558305wg) obj2;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (a.LIZ == b.LIZ && a.LIZIZ == b.LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0062, code lost:
    
        if (r0 != null) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$20(kotlin.jvm.internal.AFLambdaS443S0000000_30 r10, java.lang.Object r11, java.lang.Object r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 854
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS443S0000000_30.invoke$20(kotlin.jvm.internal.AFLambdaS443S0000000_30, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
