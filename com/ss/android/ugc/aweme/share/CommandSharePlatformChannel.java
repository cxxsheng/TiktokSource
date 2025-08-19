package com.ss.android.ugc.aweme.share;

import X.AbstractC20673315oG;
import X.C1093370eRw;
import X.C1094370eTY;
import X.C1094630eTy;
import X.C1094660eU1;
import X.C1094720eU7;
import X.C19914512pA;
import X.C20662215mT;
import X.InterfaceC1094210eTI;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.feed.share.command.Command;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.sharer.ext.CommandWrapperChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class CommandSharePlatformChannel extends CommandWrapperChannel {
    public static final Lazy<Map<String, String>> g = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(590));
    public final int b;
    public final SharePackage c;
    public final C20662215mT d;
    public final ShareCommandParams e;
    public final ShareCommandParams f;

    @Override // com.ss.android.ugc.aweme.sharer.ext.CommandWrapperChannel
    public final void LJ(Context context, AbstractC20673315oG content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ext.CommandWrapperChannel, com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final boolean LJI(Context context, AbstractC20673315oG content) {
        Command commandLJIIL;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f.LIZJ(context, this.c, true);
        this.c.getExtras().putString("click_button", this.a.key());
        boolean z = this.c.getExtras().getBoolean("without_dialog", false);
        C1094660eU1 c1094660eU1 = new C1094660eU1();
        c1094660eU1.LJII = this.b;
        CommandMessage commandMessage = this.f.LJIIJ(this.c);
        Intrinsics.checkNotNullParameter(commandMessage, "commandMessage");
        c1094660eU1.LJIIIIZZ = commandMessage;
        c1094660eU1.LJIIIZ = "share_video";
        String channel = this.a.key();
        Intrinsics.checkNotNullParameter(channel, "channel");
        c1094660eU1.LIZLLL = channel;
        HashMap<String, String> mapLJIILJJIL = this.f.LJIILJJIL(this.c);
        mapLJIILJJIL.put("share_platform", this.a.key());
        c1094660eU1.LJ = mapLJIILJJIL;
        c1094660eU1.LJIIJ = this.f.LJIIIIZZ(this.c);
        c1094660eU1.LIZ(this.f.LJIIZILJ(this.c));
        c1094660eU1.LJIILJJIL = this.c.getIdentifier();
        c1094660eU1.LJIIL = this.c.getExtras().getString("enter_from");
        c1094660eU1.LJIILIIL = this.c.getExtras().getBoolean("has_benefit", false);
        c1094660eU1.LJI = this.c.getExtras().getBoolean("go_to_app_without_dialog", false);
        c1094660eU1.LJIIJJI = this.f.LJIILIIL(this.c, this.a.key());
        if (z) {
            c1094660eU1.LJFF = true;
        }
        C1094720eU7 c1094720eU7 = new C1094720eU7(c1094660eU1);
        HashMap map = new HashMap();
        map.put("schema_type", Integer.valueOf(this.b));
        map.put("object_id", this.c.getIdentifier());
        String string = this.c.getExtras().getString("enter_from");
        if (string == null) {
            string = "";
        }
        map.put("enter_from", string);
        map.put("click_area", this.a.key());
        map.put("user_id", PlatformAbility.LIZIZ.getAccount().LIZ());
        Object obj = this.c.getExtras().get("panel_name");
        if (obj == null) {
            obj = "share_3row_panel";
        }
        map.put("panel_name", obj);
        C19914512pA.LIZ(map);
        C1093370eRw.LIZIZ(map);
        ShareCommandParams shareCommandParams = this.e;
        if (shareCommandParams != null) {
            commandLJIIL = shareCommandParams.LJIIL(this.c);
        } else {
            commandLJIIL = null;
        }
        c1094720eU7.LJIIL = commandLJIIL;
        c1094720eU7.LJIILIIL.putStringArrayList("command_dialog_bg", this.c.getExtras().getStringArrayList("command_dialog_bg"));
        c1094720eU7.LJIILIIL.putString("check_box_title", this.c.getExtras().getString("check_box_title"));
        ShareUtilImpl.LJJJLIIL().LJJIJIL(c1094720eU7, context, new C1094630eTy() { // from class: X.0eTx
            @Override // X.C1094630eTy
            public final void LIZLLL() {
                C1094630eTy c1094630eTy;
                CommandSharePlatformChannel commandSharePlatformChannel = this.LIZ;
                commandSharePlatformChannel.f.LIZLLL(commandSharePlatformChannel.b, commandSharePlatformChannel.c, commandSharePlatformChannel.d);
                C20662215mT c20662215mT = this.LIZ.d;
                if (c20662215mT != null && (c1094630eTy = c20662215mT.LIZIZ) != null) {
                    c1094630eTy.LIZLLL();
                }
                CrashlyticsWrapper.log(4, "CommandSharePlatformChannel", "cancel go to others app.");
            }

            @Override // X.C1094630eTy
            public final void LIZIZ() {
                C1094630eTy c1094630eTy;
                String itemType = this.LIZ.c.getItemType();
                if (this.LIZ.c.getExtras().getBoolean("has_benefit")) {
                    itemType = "share_copy_token";
                }
                C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(this.LIZ.c.getExtras().getString("ecom_share_track_params"), itemType, this.LIZ.a.key(), "token", null, null);
                CommandSharePlatformChannel commandSharePlatformChannel = this.LIZ;
                commandSharePlatformChannel.f.LJII(commandSharePlatformChannel.b, commandSharePlatformChannel.c, commandSharePlatformChannel.d);
                C20662215mT c20662215mT = this.LIZ.d;
                if (c20662215mT != null && (c1094630eTy = c20662215mT.LIZIZ) != null) {
                    c1094630eTy.LIZIZ();
                }
                CrashlyticsWrapper.log(4, "CommandSharePlatformChannel", "go to others app.");
            }

            @Override // X.C1094630eTy
            public final void LIZJ(String desc) {
                C1094630eTy c1094630eTy;
                Intrinsics.checkNotNullParameter(desc, "desc");
                CommandSharePlatformChannel commandSharePlatformChannel = this.LIZ;
                ShareCommandParams shareCommandParams2 = commandSharePlatformChannel.f;
                int i = commandSharePlatformChannel.b;
                String string2 = commandSharePlatformChannel.c.getExtras().getString("enter_from");
                if (string2 == null) {
                    string2 = "";
                }
                shareCommandParams2.LJIJ(i, string2, this.LIZ.c);
                C20662215mT c20662215mT = this.LIZ.d;
                if (c20662215mT != null && (c1094630eTy = c20662215mT.LIZIZ) != null) {
                    c1094630eTy.LIZJ(desc);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("shareCommand success, command:");
                sb.append(desc);
                CrashlyticsWrapper.log(4, "CommandSharePlatformChannel", StringBuilderCache.release(sb));
            }

            @Override // X.C1094630eTy
            public final void LIZ(C1094720eU7 config, Context context2) {
                C1094630eTy c1094630eTy;
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(context2, "context");
                super.LIZ(config, context2);
                CommandSharePlatformChannel commandSharePlatformChannel = this.LIZ;
                commandSharePlatformChannel.f.LJFF(commandSharePlatformChannel.c, commandSharePlatformChannel.d);
                C20662215mT c20662215mT = this.LIZ.d;
                if (c20662215mT != null && (c1094630eTy = c20662215mT.LIZIZ) != null) {
                    c1094630eTy.LIZ(config, context2);
                }
                CrashlyticsWrapper.log(6, "CommandSharePlatformChannel", "shareCommand fail");
            }
        });
        this.f.LJ(this.c, this.d);
        return true;
    }

    public /* synthetic */ CommandSharePlatformChannel(int i, SharePackage sharePackage, InterfaceC1094210eTI interfaceC1094210eTI, C20662215mT c20662215mT, int i2) {
        this(i, sharePackage, interfaceC1094210eTI, (i2 & 8) != 0 ? null : c20662215mT, (ShareCommandParams) null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommandSharePlatformChannel(int i, SharePackage sharePackage, InterfaceC1094210eTI channel, C20662215mT c20662215mT, ShareCommandParams shareCommandParams) {
        super(channel);
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.b = i;
        this.c = sharePackage;
        this.d = c20662215mT;
        this.e = shareCommandParams;
        if (shareCommandParams == null && (shareCommandParams = C1094370eTY.LIZ(i)) == null) {
            shareCommandParams = new ShareCommandParams();
        }
        this.f = shareCommandParams;
    }
}
