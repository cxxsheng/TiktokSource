package com.ss.android.ugc.aweme.feed.long_press_panel.takemessage;

import X.C1083570eC8;
import X.C1848030y58;
import X.C1D8Q;
import X.C2255111D8g;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.SharePanelIMMultiMessageExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelIMShareView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.experiment.IMShareVideoSuccessMobFixExp;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS0S1910000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class TakeMessageServiceImpl {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(428));

    public final IShareUtilService LIZIZ() {
        return (IShareUtilService) this.LIZ.getValue();
    }

    public static boolean LIZ(SharePackage sharePackage) {
        if (!Intrinsics.areEqual(sharePackage.getItemType(), "luna_page") && !Intrinsics.areEqual(sharePackage.getItemType(), "music_card")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:255:0x064e  */
    /* JADX WARN: Type inference failed for: r1v8, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r33, final com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext r34, com.ss.android.ugc.aweme.im.service.model.IMContact r35, final com.ss.android.ugc.aweme.sharer.ui.SharePackage r36) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.takemessage.TakeMessageServiceImpl.LIZJ(com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams, com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext, com.ss.android.ugc.aweme.im.service.model.IMContact, com.ss.android.ugc.aweme.sharer.ui.SharePackage):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x06c7  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x06de  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x06e3  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x06e5  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x06e8  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x06ee  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x06f1  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x06fc  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0742  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x079d  */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.android.ugc.aweme.im.service.model.IMContact r36, final android.content.Context r37, final com.ss.android.ugc.aweme.sharer.ui.SharePackage r38, com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager r39) {
        /*
            Method dump skipped, instructions count: 2020
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.takemessage.TakeMessageServiceImpl.LIZLLL(com.ss.android.ugc.aweme.im.service.model.IMContact, android.content.Context, com.ss.android.ugc.aweme.sharer.ui.SharePackage, com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager):void");
    }

    public final void LJIIJ(FragmentActivity activity, IMContact contact, SharePackage sharePackage, SimpleImShareCallback simpleImShareCallback, Function1<? super String, Unit> function1) {
        Bundle extras;
        Bundle extras2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(contact, "contact");
        Aweme awemeExtractAwemeFromSharePackage = LIZIZ().extractAwemeFromSharePackage(sharePackage);
        if (awemeExtractAwemeFromSharePackage != null) {
            UrlModel awemeCover = ShareServiceImpl.LIZIZ().getAwemeCover(activity, awemeExtractAwemeFromSharePackage);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(' ');
            sb.append(contact.getDisplayName());
            sb.append(' ');
            String strRelease = StringBuilderCache.release(sb);
            String string = ResUtilKt.getString(R.string.__res_0x7f111b22);
            String string2 = ResUtilKt.getString(R.string.__res_0x7f111b20);
            String string3 = ResUtilKt.getString(R.string.__res_0x7f117ac1);
            C1848030y58 c1848030y58 = new C1848030y58(awemeExtractAwemeFromSharePackage, strRelease, awemeCover, string, string2);
            c1848030y58.LIZIZ.setEditHintStr(string3);
            c1848030y58.LIZJ.LIZJ = 3;
            if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
                extras.putBoolean("reply_aweme_msg", true);
            } else {
                extras = null;
            }
            c1848030y58.LJ = extras;
            if (sharePackage != null && (extras2 = sharePackage.getExtras()) != null && extras2.getBoolean("mob_extra_params")) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("mob_extra_params", "true");
                String string4 = sharePackage.getExtras().getString("enter_from", "");
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                linkedHashMap.put("enter_from", string4);
                String authorUid = awemeExtractAwemeFromSharePackage.getAuthorUid();
                if (authorUid == null) {
                    authorUid = "";
                }
                linkedHashMap.put("author_id", authorUid);
                String aid = awemeExtractAwemeFromSharePackage.getAid();
                if (aid == null) {
                    aid = "";
                }
                linkedHashMap.put("group_id", aid);
                String string5 = sharePackage.getExtras().getString("enter_method", "");
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                linkedHashMap.put("enter_method", string5);
                String string6 = sharePackage.getExtras().getString("postscript_type", "");
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                linkedHashMap.put("postscript_type", string6);
                String string7 = sharePackage.getExtras().getString("button_type", "");
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                linkedHashMap.put("button_type", string7);
                String string8 = sharePackage.getExtras().getString("button_name", "");
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                linkedHashMap.put("button_name", string8);
                c1848030y58.LJFF = linkedHashMap;
            }
            c1848030y58.LJIIL = function1;
            IMProxy.get().getShareService().LJJLIIIJILLIZJL(activity, c1848030y58, contact, simpleImShareCallback);
        }
    }

    public final void LJIIIZ(IMContact contact, LongPressPanelParams params, LongPressPanelContext context, SharePackage sharePackage, LongPressPanelIMShareView longPressPanelIMShareView, Function1 function1) {
        boolean z;
        Bundle extras;
        Bundle extras2;
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Aweme awemeExtractAwemeFromSharePackage = LIZIZ().extractAwemeFromSharePackage(sharePackage);
        if (awemeExtractAwemeFromSharePackage != null) {
            if (sharePackage != null && (extras2 = sharePackage.getExtras()) != null) {
                z = extras2.getBoolean("dismissDialogAfterShare", true);
            } else {
                z = true;
            }
            boolean z2 = false;
            if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
                z2 = extras.getBoolean("is_recent_chat_contact", false);
            }
            params.y.getExtras().putBoolean("from_take_message_service", true);
            C1083570eC8 c1083570eC8 = new C1083570eC8(awemeExtractAwemeFromSharePackage, params, context, contact, sharePackage, function1);
            c1083570eC8.LJIIJJI = z;
            c1083570eC8.LJIIJ = z2;
            c1083570eC8.LJ(longPressPanelIMShareView);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042 A[PHI: r14
      0x0042: PHI (r14v3 java.lang.String) = (r14v0 java.lang.String), (r14v4 java.lang.String) binds: [B:16:0x0040, B:14:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0050 A[PHI: r14
      0x0050: PHI (r14v1 java.lang.String) = (r14v0 java.lang.String), (r14v3 java.lang.String), (r14v3 java.lang.String) binds: [B:16:0x0040, B:18:0x0046, B:20:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> r33, java.lang.String r34, android.content.Context r35, com.ss.android.ugc.aweme.sharer.ui.SharePackage r36, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback r37, com.ss.android.ugc.aweme.sharer.ui.ITipParams r38, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r39) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.takemessage.TakeMessageServiceImpl.LJIIIIZZ(java.util.List, java.lang.String, android.content.Context, com.ss.android.ugc.aweme.sharer.ui.SharePackage, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback, com.ss.android.ugc.aweme.sharer.ui.ITipParams, kotlin.jvm.functions.Function1):void");
    }

    public final void LJI(LongPressPanelParams params, LongPressPanelContext context, List<IMContact> contactList, String str, SharePackage sharePackage, IImShareCallback iImShareCallback, ITipParams iTipParams, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        if (contactList.isEmpty()) {
            return;
        }
        Aweme awemeExtractAwemeFromSharePackage = LIZIZ().extractAwemeFromSharePackage(sharePackage);
        if (awemeExtractAwemeFromSharePackage == null && !LIZ(sharePackage)) {
            if (!((Boolean) SharePanelIMMultiMessageExp.LIZ.getValue()).booleanValue()) {
                return;
            }
            LJ(params, context, contactList, str, sharePackage, iImShareCallback, iTipParams, function1, null, false);
        } else {
            C2255111D8g.LIZIZ.LJI(new C1D8Q(awemeExtractAwemeFromSharePackage, contactList, new ALambdaS0S1910000_24(awemeExtractAwemeFromSharePackage, (Aweme) PrivacyPermissionService.LIZIZ.LIZ(awemeExtractAwemeFromSharePackage), (boolean) this, (TakeMessageServiceImpl) params, (LongPressPanelParams) context, (LongPressPanelContext) contactList, (List<IMContact>) str, (String) sharePackage, (SharePackage) iImShareCallback, (IImShareCallback) iTipParams, (ITipParams) function1, (Function1<? super Boolean, Unit>) 1)));
        }
    }

    public final void LJII(List<IMContact> contactList, String str, Context context, SharePackage sharePackage, IImShareCallback iImShareCallback, ActionsManager actionsManager, ITipParams iTipParams, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        if (contactList.isEmpty()) {
            return;
        }
        Aweme awemeExtractAwemeFromSharePackage = LIZIZ().extractAwemeFromSharePackage(sharePackage);
        if (awemeExtractAwemeFromSharePackage != null || (sharePackage != null && LIZ(sharePackage))) {
            C2255111D8g.LIZIZ.LJI(new C1D8Q(awemeExtractAwemeFromSharePackage, contactList, new ALambdaS0S1910000_24(awemeExtractAwemeFromSharePackage, (Aweme) PrivacyPermissionService.LIZIZ.LIZ(awemeExtractAwemeFromSharePackage), (boolean) this, (TakeMessageServiceImpl) contactList, (List<IMContact>) str, (String) context, (Context) sharePackage, (SharePackage) iImShareCallback, (IImShareCallback) actionsManager, (ActionsManager) iTipParams, (ITipParams) function1, (Function1<? super Boolean, Unit>) 0)));
        } else {
            if (!((Boolean) SharePanelIMMultiMessageExp.LIZ.getValue()).booleanValue()) {
                return;
            }
            LJFF(contactList, str, context, sharePackage, iImShareCallback, actionsManager, iTipParams, function1, null, false);
        }
    }

    public final void LJ(final LongPressPanelParams longPressPanelParams, final LongPressPanelContext longPressPanelContext, final List<IMContact> list, final String str, final SharePackage sharePackage, IImShareCallback iImShareCallback, ITipParams iTipParams, final Function1<? super Boolean, Unit> function1, final Aweme aweme, final boolean z) {
        Bundle extras;
        Bundle extras2;
        Bundle extras3;
        if (sharePackage != null && (extras3 = sharePackage.getExtras()) != null) {
            extras3.putBoolean("hideBottomTips", false);
        }
        if (!IMShareVideoSuccessMobFixExp.LIZ()) {
            if (sharePackage != null && (extras2 = sharePackage.getExtras()) != null) {
                extras2.putBoolean("ignore_pipe_line_video_success_report", true);
            }
        } else if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            extras.remove("ignore_pipe_line_video_success_report");
        }
        final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(IMProxy.get().getShareService().LJJL((IMContact) it.next())));
        }
        IMProxy.get().getShareService().LLI(longPressPanelContext.LIZIZ(), new Callback() { // from class: X.0eCF
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:225:0x0527  */
            /* JADX WARN: Removed duplicated region for block: B:233:0x055e  */
            /* JADX WARN: Removed duplicated region for block: B:236:0x056b  */
            /* JADX WARN: Removed duplicated region for block: B:239:0x057e  */
            /* JADX WARN: Removed duplicated region for block: B:249:0x05bd  */
            /* JADX WARN: Removed duplicated region for block: B:256:0x05d2  */
            /* JADX WARN: Removed duplicated region for block: B:264:0x060f  */
            /* JADX WARN: Removed duplicated region for block: B:267:0x063c  */
            /* JADX WARN: Removed duplicated region for block: B:270:0x065d  */
            /* JADX WARN: Removed duplicated region for block: B:273:0x066d  */
            /* JADX WARN: Removed duplicated region for block: B:279:0x06c4  */
            /* JADX WARN: Removed duplicated region for block: B:282:0x06e2  */
            /* JADX WARN: Removed duplicated region for block: B:285:0x076a  */
            /* JADX WARN: Removed duplicated region for block: B:297:0x07ac  */
            /* JADX WARN: Removed duplicated region for block: B:298:0x07ae  */
            /* JADX WARN: Removed duplicated region for block: B:299:0x07b0  */
            /* JADX WARN: Removed duplicated region for block: B:303:0x07c4  */
            /* JADX WARN: Removed duplicated region for block: B:305:0x07cc  */
            /* JADX WARN: Removed duplicated region for block: B:306:0x07d0  */
            /* JADX WARN: Removed duplicated region for block: B:310:0x07ee  */
            /* JADX WARN: Removed duplicated region for block: B:320:0x0818  */
            /* JADX WARN: Removed duplicated region for block: B:342:0x08c8  */
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run(java.lang.Object r47) {
                /*
                    Method dump skipped, instructions count: 2729
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1083640eCF.run(java.lang.Object):void");
            }
        }, iImShareCallback, iTipParams, sharePackage, str, list);
    }

    @Deprecated(message = "使用不带 ActionsManager 参数的方法")
    public final void LJFF(final List<IMContact> list, final String str, final Context context, final SharePackage sharePackage, IImShareCallback iImShareCallback, final ActionsManager actionsManager, ITipParams iTipParams, final Function1<? super Boolean, Unit> function1, final Aweme aweme, final boolean z) {
        Bundle extras;
        Bundle extras2;
        Bundle extras3;
        if (sharePackage != null && (extras3 = sharePackage.getExtras()) != null) {
            extras3.putBoolean("hideBottomTips", false);
        }
        if (!IMShareVideoSuccessMobFixExp.LIZ()) {
            if (sharePackage != null && (extras2 = sharePackage.getExtras()) != null) {
                extras2.putBoolean("ignore_pipe_line_video_success_report", true);
            }
        } else if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            extras.remove("ignore_pipe_line_video_success_report");
        }
        final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(IMProxy.get().getShareService().LJJL((IMContact) it.next())));
        }
        IMProxy.get().getShareService().LLI(context, new Callback() { // from class: X.0eCE
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:251:0x0569  */
            /* JADX WARN: Removed duplicated region for block: B:259:0x05a0  */
            /* JADX WARN: Removed duplicated region for block: B:262:0x05ad  */
            /* JADX WARN: Removed duplicated region for block: B:265:0x05c0  */
            /* JADX WARN: Removed duplicated region for block: B:275:0x05fd  */
            /* JADX WARN: Removed duplicated region for block: B:282:0x0612  */
            /* JADX WARN: Removed duplicated region for block: B:290:0x0642  */
            /* JADX WARN: Removed duplicated region for block: B:293:0x0659  */
            /* JADX WARN: Removed duplicated region for block: B:296:0x0686  */
            /* JADX WARN: Removed duplicated region for block: B:299:0x06a7  */
            /* JADX WARN: Removed duplicated region for block: B:302:0x06b7  */
            /* JADX WARN: Removed duplicated region for block: B:308:0x070e  */
            /* JADX WARN: Removed duplicated region for block: B:311:0x072c  */
            /* JADX WARN: Removed duplicated region for block: B:314:0x07b4  */
            /* JADX WARN: Removed duplicated region for block: B:326:0x07f6  */
            /* JADX WARN: Removed duplicated region for block: B:327:0x07f8  */
            /* JADX WARN: Removed duplicated region for block: B:328:0x07fa  */
            /* JADX WARN: Removed duplicated region for block: B:332:0x080e  */
            /* JADX WARN: Removed duplicated region for block: B:334:0x0816  */
            /* JADX WARN: Removed duplicated region for block: B:335:0x081a  */
            /* JADX WARN: Removed duplicated region for block: B:340:0x083b  */
            /* JADX WARN: Removed duplicated region for block: B:350:0x0865  */
            /* JADX WARN: Removed duplicated region for block: B:372:0x0911  */
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run(java.lang.Object r46) {
                /*
                    Method dump skipped, instructions count: 2851
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1083630eCE.run(java.lang.Object):void");
            }
        }, iImShareCallback, iTipParams, sharePackage, str, list);
    }
}
