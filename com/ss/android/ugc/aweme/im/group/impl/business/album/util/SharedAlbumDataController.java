package com.ss.android.ugc.aweme.im.group.impl.business.album.util;

import X.C0LVC;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C393520FOh;
import X.C555430Lje;
import X.C556850Llw;
import X.C556880Llz;
import X.C556930Lm4;
import X.C575280MaZ;
import com.GlobalProxyLancet;
import com.bd.im.model.group.sharedalbum.AlbumAction;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* loaded from: classes6.dex */
public final class SharedAlbumDataController {
    public static final SharedAlbumDataController LIZ = new SharedAlbumDataController();

    public static void LJI(C556930Lm4 media) {
        Intrinsics.checkNotNullParameter(media, "media");
        MainCoroutineDispatcher context = Dispatchers.getMain();
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(context), null, null, new SharedAlbumDataController$removeMediaByMedia$1(media, null), 3, null);
    }

    public final void LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        MainCoroutineDispatcher context = Dispatchers.getMain();
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(context), null, null, new SharedAlbumDataController$addMedia$1(message, null), 3, null);
    }

    public final void LJII(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        MainCoroutineDispatcher context = Dispatchers.getMain();
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(context), null, null, new SharedAlbumDataController$removeMediaByMessage$1(message, null), 3, null);
    }

    public static Object LIZIZ(Message message, Continuation continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new SharedAlbumDataController$addMediaRequest$2(message, null), continuation);
    }

    public static Object LJIIIIZZ(C556880Llz c556880Llz, Continuation continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new SharedAlbumDataController$removeMediaRequest$2(c556880Llz, null), continuation);
    }

    public static void LJIIIZ(C393520FOh c393520FOh, int i) {
        String strLIZIZ;
        boolean z;
        if (c393520FOh != null) {
            strLIZIZ = c393520FOh.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), strLIZIZ, 0, 12);
        } else {
            C1745020vOz.LJII(C1740710vI2.LIZJ(), i, 0, 12);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(X.C0LV4 r5, X.C556880Llz r6) {
        /*
            r3 = 1
            r4 = 0
            if (r5 == 0) goto L41
            boolean r0 = r5.LIZLLL()
            if (r0 != r3) goto L3a
            android.content.Context r2 = X.C1740710vI2.LIZJ()
            r1 = 2131839647(0x7f114a9f, float:1.9312551E38)
            r0 = 12
            X.C1745020vOz.LJII(r2, r1, r4, r0)
            X.0Lf1 r2 = X.C552560Lf1.LIZ
            java.lang.String r0 = r6.LIZIZ()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            r0 = 0
            r2.LIZIZ(r1, r0)
            X.0LSy r2 = new X.0LSy
            long r0 = r6.LIZ()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = r6.LIZIZ()
            r2.<init>(r1, r0)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r2)
            if (r5 == 0) goto L41
        L3a:
            boolean r0 = r5.LIZLLL()
            if (r0 != r3) goto L41
            return
        L41:
            com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController r0 = com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController.LIZ
            r0.getClass()
            r0 = 2131839646(0x7f114a9e, float:1.931255E38)
            LJIIIZ(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController.LIZJ(X.0LV4, X.0Llz):void");
    }

    public final void LJFF(Aweme aweme, AlbumAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        List<Integer> list = C575280MaZ.LIZ;
        Message messageLIZJ = C575280MaZ.LIZJ(aweme, true);
        if (messageLIZJ == null) {
            C556850Llw.LIZ("performAwemeSharedAlbumAction error", null);
            return;
        }
        int i = C0LVC.LIZ[action.ordinal()];
        if (i != 1) {
            if (i == 2) {
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("click_location", "remove_from_photo_album"));
                mapMutableMapOf.putAll(C555430Lje.LIZ(aweme));
                String conversationId = messageLIZJ.getConversationId();
                conversationId.toString();
                C555430Lje.LIZIZ(conversationId, mapMutableMapOf, true);
                LJII(messageLIZJ);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("click_location", "add_to_photo_album"));
        mapMutableMapOf2.putAll(C555430Lje.LIZ(aweme));
        String conversationId2 = messageLIZJ.getConversationId();
        conversationId2.toString();
        C555430Lje.LIZIZ(conversationId2, mapMutableMapOf2, true);
        LIZ(messageLIZJ);
    }

    public static Object LIZLLL(long j, List list, Continuation continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new SharedAlbumDataController$getMediaById$2(j, list, null), continuation);
    }

    public static Object LJ(long j, long j2, int i, Continuation continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new SharedAlbumDataController$getMediaList$2(j, j2, i, null), continuation);
    }
}
