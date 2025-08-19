package com.ss.android.ugc.aweme.shortvideo.uikit.factory;

import X.C1257840ijD;
import X.C676260QXt;
import X.C677850Qbc;
import X.InterfaceC1396420mKj;
import X.InterfaceC683340QkT;
import android.content.Context;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.uikit.impl.CreativeStyleToastServiceImpl$creativeToast$1;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class CreativeStyleToastFactory {
    public static final CreativeStyleToastFactory LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C1257840ijD LIZJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes2.dex */
    public static final class ToastScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ToastScene[] $VALUES;
        public static final ToastScene ALBUM;
        public static final ToastScene DEFAULT;
        public static final ToastScene DRAFT;
        public static final ToastScene EDIT;
        public static final ToastScene PUBLISH;
        public static final ToastScene RECORD;

        public static EnumEntries<ToastScene> getEntries() {
            return $ENTRIES;
        }

        public static ToastScene[] values() {
            return (ToastScene[]) $VALUES.clone();
        }

        static {
            ToastScene toastScene = new ToastScene("DEFAULT", 0);
            DEFAULT = toastScene;
            ToastScene toastScene2 = new ToastScene("RECORD", 1);
            RECORD = toastScene2;
            ToastScene toastScene3 = new ToastScene("EDIT", 2);
            EDIT = toastScene3;
            ToastScene toastScene4 = new ToastScene("PUBLISH", 3);
            PUBLISH = toastScene4;
            ToastScene toastScene5 = new ToastScene("DRAFT", 4);
            DRAFT = toastScene5;
            ToastScene toastScene6 = new ToastScene("ALBUM", 5);
            ALBUM = toastScene6;
            ToastScene[] toastSceneArr = {toastScene, toastScene2, toastScene3, toastScene4, toastScene5, toastScene6};
            $VALUES = toastSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(toastSceneArr);
        }

        public static ToastScene valueOf(String str) {
            return (ToastScene) Enum.valueOf(ToastScene.class, str);
        }

        public ToastScene(String str, int i) {
        }
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(CreativeStyleToastFactory.class, "toastService", "getToastService()Lcom/ss/android/ugc/aweme/shortvideo/uikit/ICreativeStyleToastService;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZ = new CreativeStyleToastFactory();
        LIZJ = new C1257840ijD(AFLambdaS327S0000000_29.get$arr$(540));
    }

    @JvmStatic
    public static final InterfaceC683340QkT LIZJ(Context context, String str) {
        if (context != null && str != null) {
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = str;
            InterfaceC683340QkT interfaceC683340QkTLIZ = LIZ(context, c677850Qbc);
            interfaceC683340QkTLIZ.show();
            return interfaceC683340QkTLIZ;
        }
        return null;
    }

    @JvmStatic
    public static final InterfaceC683340QkT LIZ(final Context context, final C677850Qbc toastBuilder) {
        CreativeStyleToastServiceImpl$creativeToast$1 creativeStyleToastServiceImpl$creativeToast$1LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(toastBuilder, "toastBuilder");
        CreativeStyleToastFactory creativeStyleToastFactory = LIZ;
        creativeStyleToastFactory.getClass();
        InterfaceC1396420mKj interfaceC1396420mKj = (InterfaceC1396420mKj) LIZJ.getValue(creativeStyleToastFactory, LIZIZ[0]);
        if (interfaceC1396420mKj == null || (creativeStyleToastServiceImpl$creativeToast$1LIZ = interfaceC1396420mKj.LIZ(context, toastBuilder)) == null) {
            return new InterfaceC683340QkT() { // from class: X.0LBO
                @Override // X.InterfaceC683340QkT
                public final void hide() {
                }

                @Override // X.InterfaceC683340QkT
                public final void show() {
                    String str = toastBuilder.LIZ.LIZ;
                    if (str != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, str, 1));
                    }
                }
            };
        }
        return creativeStyleToastServiceImpl$creativeToast$1LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    @JvmStatic
    public static final InterfaceC683340QkT LIZIZ(int i, Context context) {
        if (context != null) {
            C677850Qbc c677850Qbc = new C677850Qbc();
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            c677850Qbc.LIZ.LIZ = context.getString(i);
            InterfaceC683340QkT interfaceC683340QkTLIZ = LIZ(context, c677850Qbc);
            interfaceC683340QkTLIZ.show();
            return interfaceC683340QkTLIZ;
        }
        return null;
    }

    @JvmStatic
    public static final InterfaceC683340QkT LIZLLL(Context context, String str, ToastScene toastScene) {
        Intrinsics.checkNotNullParameter(toastScene, "toastScene");
        if (context != null && str != null) {
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = str;
            if (toastScene == ToastScene.PUBLISH) {
                c677850Qbc.LIZ(new C676260QXt(17, 0.0d, 6));
            }
            InterfaceC683340QkT interfaceC683340QkTLIZ = LIZ(context, c677850Qbc);
            interfaceC683340QkTLIZ.show();
            return interfaceC683340QkTLIZ;
        }
        return null;
    }

    @JvmStatic
    public static final void LJ(Context context, int i, ToastScene toastScene) {
        Intrinsics.checkNotNullParameter(toastScene, "toastScene");
        if (context != null) {
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = context.getString(i);
            if (toastScene == ToastScene.PUBLISH) {
                c677850Qbc.LIZ(new C676260QXt(17, 0.0d, 6));
            }
            LIZ(context, c677850Qbc).show();
        }
    }
}
