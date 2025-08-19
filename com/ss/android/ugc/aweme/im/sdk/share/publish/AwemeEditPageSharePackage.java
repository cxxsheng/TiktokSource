package com.ss.android.ugc.aweme.im.sdk.share.publish;

import X.C1087030eHi;
import X.C1087670eIk;
import X.C1091770ePM;
import X.InterfaceC1084240eDD;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.LongPressPanelClickEvent;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.EditPageImChatModel;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.EditPageSaveDraftModel;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.EditPageSaveLocalModel;
import com.ss.android.ugc.aweme.share.LinkDefaultSharePackage;
import com.ss.android.ugc.aweme.share.SimpleNewSharePanel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AwemeEditPageSharePackage extends LinkDefaultSharePackage {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeEditPageSharePackage(SharePackage.Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    public static final class Companion {
        public static void LIZ(Activity activity, LongPressDialogConfig longPressDialogConfig) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(longPressDialogConfig, "longPressDialogConfig");
            final Function2<LongPressPanelClickEvent, Bundle, Unit> function2LJJIIJ = longPressDialogConfig.LJJIIJ();
            SharePackage.Builder builder = new SharePackage.Builder();
            builder.itemType("edit_page");
            AwemeEditPageSharePackage awemeEditPageSharePackage = new AwemeEditPageSharePackage(builder);
            C1087030eHi c1087030eHiLIZ = C1087670eIk.LIZ(new InterfaceC1084240eDD() { // from class: X.0ePN
                @Override // X.InterfaceC1084240eDD
                public final void LIZ(Context context, SharePackage sharePackage) {
                    C1091790ePO.LIZ(sharePackage, context);
                }

                @Override // X.InterfaceC1084240eDD
                public final void LIZIZ(Context context, SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    Intrinsics.checkNotNullParameter(context, "context");
                    C1091790ePO.LIZJ(sharePackage, context);
                    Function2<LongPressPanelClickEvent, Bundle, Unit> function2 = function2LJJIIJ;
                    if (function2 != null) {
                        function2.invoke(LongPressPanelClickEvent.DISMISS_DIALOG, null);
                    }
                }

                @Override // X.InterfaceC1084240eDD
                public final void LIZLLL(Long l, C1069070dok c1069070dok, SharePackage sharePackage, Context context) {
                    C1091790ePO.LIZIZ(this, sharePackage, context);
                }

                @Override // X.InterfaceC1084240eDD
                public final void onChannelShare(String channelKey, boolean z, SharePackage sharePackage, Context context) {
                    Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    Intrinsics.checkNotNullParameter(context, "context");
                }
            }, null, -1);
            c1087030eHiLIZ.LJIJI = function2LJJIIJ;
            c1087030eHiLIZ.LJIJJ = true;
            C1091770ePM c1091770ePM = new C1091770ePM(activity, awemeEditPageSharePackage, c1087030eHiLIZ);
            Boolean boolLJJIFFI = longPressDialogConfig.LJJIFFI();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(boolLJJIFFI, bool)) {
                c1091770ePM.LIZ(new EditPageSaveLocalModel(function2LJJIIJ));
            }
            if (Intrinsics.areEqual(longPressDialogConfig.LJJI(), bool)) {
                c1091770ePM.LIZ(new EditPageSaveDraftModel(function2LJJIIJ));
            }
            c1091770ePM.LIZ(new EditPageImChatModel(function2LJJIIJ));
            awemeEditPageSharePackage.getExtras().putString("panel_name", "share_2row_panel");
            awemeEditPageSharePackage.getExtras().putString("schema_type", "4");
            new SimpleNewSharePanel(c1091770ePM).LIZ(AFLambdaS382S0000000_24.get$arr$(95));
        }
    }
}
