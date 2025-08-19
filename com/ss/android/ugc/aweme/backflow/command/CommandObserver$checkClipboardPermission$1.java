package com.ss.android.ugc.aweme.backflow.command;

import X.C0WH6;
import X.C1128270fME;
import X.C1155710g4U;
import X.C20716515vE;
import X.InterfaceC20706915tg;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.ug.UGClipboardUtils;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.backflow.command.utils.RecordStage;
import com.ss.android.ugc.aweme.deeplink.settings.ZlinkClipboardPermissionSettings;
import com.ss.android.ugc.aweme.experiment.ReflowOptAllInOneExp;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONException;

/* loaded from: classes38.dex */
public final class CommandObserver$checkClipboardPermission$1 implements InterfaceC20706915tg {
    public final /* synthetic */ CommandObserver LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ Bundle LIZJ;
    public final /* synthetic */ Context LIZLLL;

    @Override // X.InterfaceC20706915tg
    public final void onFail() {
        CommandObserver commandObserver = CommandObserver.j;
        CommandObserver.n.getAndSet(true);
        CommandObserver.k = false;
        this.LIZ.LJFF(this.LIZLLL, this.LIZJ);
    }

    @Override // X.InterfaceC20706915tg
    public final void onSuccess() throws JSONException {
        if (((Boolean) ReflowOptAllInOneExp.LIZ.getValue()).booleanValue()) {
            ShareCommandUtils.LIZ.getClass();
            BuildersKt__Builders_commonKt.launch$default(ShareCommandUtils.LIZIZ, null, null, new CommandObserver$checkClipboardPermission$1$onSuccess$1(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, null), 3, null);
            return;
        }
        CommandObserver commandObserver = this.LIZ;
        String str = this.LIZIZ;
        Bundle bundle = this.LIZJ;
        commandObserver.getClass();
        C1128270fME c1128270fME = C1128270fME.a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        RecordStage recordStage = RecordStage.BEF_READ;
        c1128270fME.getClass();
        C1128270fME.LJIJI(jCurrentTimeMillis, recordStage, null);
        ClipData clipDataLIZLLL = C20716515vE.LIZLLL(commandObserver.f);
        commandObserver.d = clipDataLIZLLL;
        commandObserver.e = C20716515vE.LJ(clipDataLIZLLL);
        C1128270fME.LJIJI(System.currentTimeMillis(), RecordStage.READ, null);
        CrashlyticsWrapper.log("CommandObserver", "start this lego task");
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        String[] strArrLJFF = C20716515vE.LJFF(commandObserver.e, commandObserver.LIZIZ());
        String str2 = strArrLJFF[0];
        String str3 = strArrLJFF[1];
        String string = bundle.getString("reflowtime", commandObserver.LIZIZ());
        ArrayList<String> stringArrayList = bundle.getStringArrayList("support_backflow_type");
        HashMap map = new HashMap(1);
        C1155710g4U.LIZ("handle command", null);
        if (stringArrayList != null && !CollectionsKt___CollectionsKt.contains(stringArrayList, str3)) {
            map.put("msg", "unsupport type");
            C1155710g4U.LIZ("handle command", map);
            CommandObserver.k = false;
        } else {
            CommandObserver commandObserver2 = CommandObserver.j;
            if (C0WH6.LIZ(str)) {
                commandObserver.LJI(str, commandObserver.e);
                map.put("msg", "smsInviteCode");
                C1155710g4U.LIZ("handle command", map);
                CrashlyticsWrapper.log(4, "CommandObserver", "checkValidSMSInviteCode smsInviteCode, return");
            } else if (C0WH6.LIZ(commandObserver.e)) {
                String str4 = commandObserver.e;
                commandObserver.LJI(str4, str4);
                map.put("msg", "checkValidSMSInviteCode");
                C1155710g4U.LIZ("handle command", map);
                CrashlyticsWrapper.log(4, "CommandObserver", "checkValidSMSInviteCode clipStr, return");
            } else {
                ShareCommandUtils shareCommandUtils = ShareCommandUtils.LIZ;
                String str5 = commandObserver.e;
                shareCommandUtils.getClass();
                boolean zLJI = ShareCommandUtils.LJI(str2, str3, str5, bundle);
                commandObserver.g = zLJI;
                if (!zLJI) {
                    String str6 = commandObserver.e;
                    Intrinsics.checkNotNull(string);
                    commandObserver.LIZJ(bundle, str2, str3, str6, string, false);
                }
                if (ZlinkClipboardPermissionSettings.LIZ()) {
                    UGClipboardUtils uGClipboardUtils = UGClipboardUtils.INSTANCE;
                    ClipboardManager clipboardManager = commandObserver.f;
                    UGPermissionsCert.LIZ.getClass();
                    commandObserver.d = uGClipboardUtils.LIZLLL(clipboardManager, UGPermissionsCert.LIZJ);
                }
                ShareDependServiceImpl.LJJLIIIJ().LJJIFFI(commandObserver.d);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("end this lego task,  duration: ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                CrashlyticsWrapper.log("CommandObserver", StringBuilderCache.release(sb));
            }
        }
        if (!this.LIZ.g) {
            return;
        }
        CommandObserver.n.getAndSet(true);
        this.LIZ.LJFF(this.LIZLLL, this.LIZJ);
    }

    public CommandObserver$checkClipboardPermission$1(CommandObserver commandObserver, String str, Bundle bundle, Context context) {
        this.LIZ = commandObserver;
        this.LIZIZ = str;
        this.LIZJ = bundle;
        this.LIZLLL = context;
    }
}
