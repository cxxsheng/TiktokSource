package com.ss.android.ugc.aweme.im.sdk.chat.platform;

import X.C0FQE;
import X.C1740710vI2;
import X.C1748690vUu;
import X.C1848800y6N;
import X.C1866710yZG;
import X.C568800MCl;
import X.InterfaceC19388810mZ;
import Y.AConsumerS123S0100000_36;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupConfigFromServerSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPlatformConfSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.MessageConfBackup;
import com.ss.android.ugc.aweme.im.sdk.abtest.MessageConfBackupSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.PlatformationBackup;
import com.ss.android.ugc.aweme.im.sdk.abtest.PlatformationBackupControlSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApiDyeHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes31.dex */
public final class MessageConfManager {
    public static final MessageConfManager LIZ = new MessageConfManager();
    public static final Object LIZIZ = new Object();
    public static IMPlatformGlobalConf LIZJ;
    public static List<MessageMenuConf> LIZLLL;
    public static GroupConfig LJ;
    public static Disposable LJFF;

    public static GroupConfig LIZIZ() {
        if (!PlatformAbility.LIZIZ.getPerfOpt().LJIIZILJ().LJIILLIIL()) {
            return LJ;
        }
        return LIZJ();
    }

    public static IMPlatformGlobalConf LJI() {
        if (LIZJ == null) {
            synchronized (LIZIZ) {
                if (LIZJ == null) {
                    LJIIJ(LJFF());
                }
            }
        }
        return LIZJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupConfig LIZJ() {
        /*
            com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupConfig r0 = com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager.LJ
            if (r0 != 0) goto L20
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0yYt r0 = r0.getPerfOpt()
            X.0iEY r0 = r0.LJIIZILJ()
            boolean r0 = r0.LJIILLIIL()
            if (r0 == 0) goto L23
            com.ss.android.ugc.aweme.im.sdk.chat.platform.IMPlatformGlobalConf r0 = LJFF()
            if (r0 == 0) goto L2e
            com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupConfig r0 = r0.getGroupConfig()
        L1e:
            com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager.LJ = r0
        L20:
            com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupConfig r0 = com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager.LJ
            return r0
        L23:
            com.ss.android.ugc.aweme.im.sdk.chat.platform.IMPlatformGlobalConf r0 = LJI()
            if (r0 == 0) goto L2e
            com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupConfig r0 = r0.getGroupConfig()
            goto L1e
        L2e:
            r0 = 0
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager.LIZJ():com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupConfig");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZLLL() {
        /*
            java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageMenuConf> r0 = com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager.LIZLLL
            if (r0 == 0) goto L11
            java.lang.String r1 = "MessageConfManager"
            java.lang.String r0 = "getMessageConfig from cache"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.e(r1, r0)
            java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageMenuConf> r0 = com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager.LIZLLL
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
        L11:
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0yYt r0 = r0.getPerfOpt()
            X.0iEY r0 = r0.LJIIZILJ()
            boolean r0 = r0.LJIILLIIL()
            if (r0 != 0) goto L34
            com.ss.android.ugc.aweme.im.sdk.chat.platform.IMPlatformGlobalConf r0 = LJFF()
            if (r0 == 0) goto L3f
            java.util.List r0 = r0.getMessageTypeSettings()
        L2b:
            com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager.LIZLLL = r0
            if (r0 != 0) goto L33
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L33:
            return r0
        L34:
            com.ss.android.ugc.aweme.im.sdk.chat.platform.IMPlatformGlobalConf r0 = LJI()
            if (r0 == 0) goto L3f
            java.util.List r0 = r0.getMessageTypeSettings()
            goto L2b
        L3f:
            r0 = 0
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager.LIZLLL():java.util.List");
    }

    public static IMPlatformGlobalConf LJFF() {
        try {
            IMPlatformGlobalConf iMPlatformGlobalConf = (IMPlatformGlobalConf) GsonUtil.LJ(IMPlatformGlobalConf.class, Keva.getRepo("im_platform_conf").getString(C0FQE.LIZ() + "global_conf", ""));
            IMLog.e("MessageConfManager", "loadLocalPlatformConf from persist:" + iMPlatformGlobalConf);
            return iMPlatformGlobalConf;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.pla.mes57", "lolocpla1con26", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("MessageConfManager", "loadLocalPlatformConf from persist fail, no persist");
            return null;
        }
    }

    public static void LJIIJ(IMPlatformGlobalConf iMPlatformGlobalConf) {
        synchronized (LIZIZ) {
            LIZJ = iMPlatformGlobalConf;
        }
    }

    public static void LJII(long j) {
        Keva repo = Keva.getRepo("im_platform_conf");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0FQE.LIZ());
        sb.append("last_update_time");
        repo.storeLong(StringBuilderCache.release(sb), j);
    }

    public static void LJIIIIZZ(String from, boolean z) {
        Intrinsics.checkNotNullParameter(from, "from");
        IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestFloatingBarTemplate from:");
        sb.append(from);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        CommonNetApiUtil.LIZ.queryFloatingBarConfigs(ImApiDyeHelper.LIZ(z)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) AFLambdaS392S0000000_34.get$arr$(239), 40), new AConsumerS123S0100000_36(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager$requestFloatingBarTemplate$disposable$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                IMModuleTag iMModuleTag2 = IMModuleTag.NewFloatingBar;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadFloatingBarTemplate fail：");
                sb2.append(th);
                IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
                return Unit.INSTANCE;
            }
        }, 40));
    }

    public static Boolean LJ(int i, Integer num) {
        String string;
        String strLIZLLL;
        Long longOrNull;
        if (num != null) {
            num.intValue();
            if (i == 9984) {
                return Boolean.TRUE;
            }
            List<MessageMenuConf> listLIZLLL = LIZLLL();
            boolean z = true;
            if (listLIZLLL.isEmpty() || Intrinsics.areEqual(((PlatformationBackup) PlatformationBackupControlSettings.LIZIZ.getValue()).getMessageConfBackup(), Boolean.TRUE)) {
                String str = C1848800y6N.LIZ;
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("from", String.valueOf(0));
                pairArr[1] = TuplesKt.to("timestamp", String.valueOf(System.currentTimeMillis()));
                CharSequence charSequenceLIZIZ = C568800MCl.LIZIZ();
                if (charSequenceLIZIZ != null) {
                    string = charSequenceLIZIZ.toString();
                } else {
                    string = null;
                }
                pairArr[2] = TuplesKt.to("did", string);
                C1866710yZG.LJFF("platform_config_backup", MapsKt__MapsKt.mapOf(pairArr));
                MessageConfBackup messageConfBackup = MessageConfBackupSettings.LIZ;
                int i2 = !listLIZLLL.isEmpty() ? 1 : 0;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getBackupConfig:reason");
                sb.append(i2);
                IMLog.e("MessageConfBackupSettings", StringBuilderCache.release(sb));
                listLIZLLL = ((MessageConfBackup) MessageConfBackupSettings.LIZIZ.getValue()).getMsgSettingList();
                if (listLIZLLL == null) {
                    listLIZLLL = CollectionsKt__CollectionsKt.emptyList();
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZLLL) {
                MessageMenuConf messageMenuConf = (MessageMenuConf) obj;
                Integer numLIZJ = messageMenuConf.LIZJ();
                if (numLIZJ != null && numLIZJ.intValue() == i && Intrinsics.areEqual(messageMenuConf.LIZ(), num)) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty() && (strLIZLLL = ((MessageMenuConf) arrayList.get(0)).LIZLLL()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZLLL)) != null) {
                long jLongValue = longOrNull.longValue();
                if (jLongValue != 0) {
                    if (C1740710vI2.LIZLLL() < jLongValue) {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            }
            return null;
        }
        return Boolean.FALSE;
    }

    public static void LIZ(boolean z, Function0 function0, final Function1 function1) {
        Disposable disposable;
        Disposable disposable2 = LJFF;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = LJFF) != null) {
            disposable.dispose();
        }
        LJFF = CommonNetApiUtil.LIZ.requestMessageConf(ImApiDyeHelper.LIZ(z), true, ImGroupConfigFromServerSetting.LIZ()).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(function0, (Function0<Unit>) 229), 40), new AConsumerS123S0100000_36((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager$doRealRequest$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                Function1<Throwable, Unit> function12 = function1;
                if (function12 != null) {
                    Intrinsics.checkNotNull(th2);
                    function12.invoke(th2);
                }
                IMModuleTag iMModuleTag = IMModuleTag.MessageConfManager;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestMessageConfig fail：");
                sb.append(th2);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, 40));
    }

    public static boolean LJIIJJI(int i, Integer num, MessageMenu menuType) {
        List<Integer> listLIZIZ;
        Intrinsics.checkNotNullParameter(menuType, "menuType");
        if (num == null) {
            return false;
        }
        num.intValue();
        List listLIZLLL = LIZLLL();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZLLL) {
            MessageMenuConf messageMenuConf = (MessageMenuConf) obj;
            Integer numLIZJ = messageMenuConf.LIZJ();
            if (numLIZJ != null && numLIZJ.intValue() == i && Intrinsics.areEqual(messageMenuConf.LIZ(), num)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty() || (listLIZIZ = ((MessageMenuConf) arrayList.get(0)).LIZIZ()) == null) {
            return false;
        }
        return listLIZIZ.contains(Integer.valueOf(menuType.getType()));
    }

    public static void LJIIIZ(final boolean z, String from, final Function0 function0, final Function1 function1) {
        boolean zLIZIZ;
        Intrinsics.checkNotNullParameter(from, "from");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getPerfOpt().LJIIZILJ().LJIILLIIL() && TextUtils.equals(from, "AwemeImManager")) {
            zLIZIZ = true;
        } else {
            zLIZIZ = C1748690vUu.LIZIZ(LIZLLL());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva repo = Keva.getRepo("im_platform_conf");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0FQE.LIZ());
        sb.append("last_update_time");
        long j = jCurrentTimeMillis - repo.getLong(StringBuilderCache.release(sb), 0L);
        if (Intrinsics.areEqual(from, "AwemeImManager")) {
            IMModuleTag iMModuleTag = IMModuleTag.INIT;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("requestMessageConfig, time passed: ");
            sb2.append(j);
            sb2.append(", gap is :");
            sb2.append(ImPlatformConfSettings.LIZ().getGlobalConfInterval());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("time passed: ");
        sb3.append(j);
        sb3.append(", gap is :");
        sb3.append(ImPlatformConfSettings.LIZ().getGlobalConfInterval());
        IMLog.e("MessageConfManager", StringBuilderCache.release(sb3));
        if (zLIZIZ && j < ImPlatformConfSettings.LIZ().getGlobalConfInterval()) {
            IMLog.e("MessageConfManager", "requestMessageConfig , still available, no need request");
            if (!platformAbility.getPerfOpt().LJIIZILJ().LJIILLIIL() && (((ImGroupConfigFromServerSetting.LIZ() && TextUtils.equals("AwemeImManager", from)) || TextUtils.equals("SessionListFragment", from)) && LJ == null)) {
                ImTask.callInBackground("MessageConfManager_preloadGroupConfigIf", new Callable() { // from class: X.0xg3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return MessageConfManager.LIZJ();
                    }
                });
            }
            if (platformAbility.getPerfOpt().LJIIZILJ().LJJIIJZLJL() && TextUtils.equals(from, "AwemeImManager")) {
                platformAbility.getPerfOpt().LJIIZILJ().LJIILIIL(new Runnable() { // from class: X.0xi7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        MessageConfManager.LJI();
                    }
                });
            }
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (platformAbility.getAccount().hasInitialized()) {
            LIZ(z, function0, function1);
        } else {
            platformAbility.getAccount().LJIILJJIL(new InterfaceC19388810mZ() { // from class: X.0xi5
                @Override // X.InterfaceC19388810mZ
                public final void onInitComplete() {
                    MessageConfManager.LIZ(z, function0, function1);
                    PlatformAbility.LIZIZ.getAccount().LJIILL(this);
                }
            });
        }
    }
}
