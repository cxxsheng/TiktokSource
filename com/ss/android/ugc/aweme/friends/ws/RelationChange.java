package com.ss.android.ugc.aweme.friends.ws;

import X.InterfaceC420270GTe;
import Y.AConsumerS97S0100000_9;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes2.dex */
public final class RelationChange implements InterfaceC420270GTe {
    public static final RelationChange a = new RelationChange();
    public static final List<Function1<Boolean, Unit>> b = new ArrayList();

    @Override // X.InterfaceC420270GTe
    public final int getService() {
        return 20165;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Method {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Method[] $VALUES;
        public static final Method SINGLEPUSH;
        public static final Method UNKNOWN;
        public final int VALUE;

        public static EnumEntries<Method> getEntries() {
            return $ENTRIES;
        }

        public final int getVALUE() {
            return this.VALUE;
        }

        public static Method[] values() {
            return (Method[]) $VALUES.clone();
        }

        static {
            Method method = new Method("UNKNOWN", 0, -1);
            UNKNOWN = method;
            Method method2 = new Method("SINGLEPUSH", 1, 1);
            SINGLEPUSH = method2;
            Method[] methodArr = {method, method2};
            $VALUES = methodArr;
            $ENTRIES = EnumEntriesKt.enumEntries(methodArr);
        }

        public static Method valueOf(String str) {
            return (Method) Enum.valueOf(Method.class, str);
        }

        public Method(String str, int i, int i2) {
            this.VALUE = i2;
        }
    }

    public final List<Integer> LIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(Method.SINGLEPUSH.getVALUE()));
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
    public final void onReceiveMsg(final WsDataHolder data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.getWsChannelMsg().getMethod() == Method.SINGLEPUSH.getVALUE()) {
            Single.create(new SingleOnSubscribe() { // from class: X.0GOR
                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<C8337037k> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    try {
                        Gson gson = GsonProvider.CC.get().getGson();
                        byte[] payload = data.getWsChannelMsg().getPayload();
                        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
                        it.onSuccess(gson.fromJson(new String(payload, Charsets.UTF_8), C8337037k.class));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.ws.RelationChange$onReceivePushMsg$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                        it.onError(e);
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) AFLambdaS353S0000000_1.get$arr$(294), 25), new AConsumerS97S0100000_9((Function1) AFLambdaS356S0000000_4.get$arr$(336), 25));
        }
    }
}
