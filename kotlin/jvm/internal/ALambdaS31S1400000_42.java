package kotlin.jvm.internal;

import X.AbstractC20613715ee;
import X.C1072300dtx;
import X.C16MP;
import X.C1914690zoe;
import X.C1994307ko;
import X.C20528315Eg;
import X.C20726215wn;
import X.C562730LvQ;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.locallife.dito.data.DitoPage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.share.multiimage.MultiImageSelectionDialog;
import com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.ActionBarMiniSchemaCommonChannel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.poi.bean.DetailEnterPage;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public class ALambdaS31S1400000_42 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS31S1400000_42 aLambdaS31S1400000_42, Object obj) {
        DitoPage ditoPage;
        C1914690zoe c1914690zoe = (C1914690zoe) obj;
        if (c1914690zoe != null && (ditoPage = c1914690zoe.LIZ) != null) {
            ((C16MP) aLambdaS31S1400000_42.l1).LJ(aLambdaS31S1400000_42.s0, (DetailEnterPage) aLambdaS31S1400000_42.l2, (Map) aLambdaS31S1400000_42.l3, ditoPage, (Map) aLambdaS31S1400000_42.l4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS31S1400000_42 aLambdaS31S1400000_42, Object obj) {
        String uid;
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null && (uid = iMUser.getUid()) != null && !StringsKt__StringsKt.isBlank(uid) && Intrinsics.areEqual(aLambdaS31S1400000_42.s0, iMUser.getSecUid())) {
            HashMap map = new HashMap(((C20528315Eg) aLambdaS31S1400000_42.l2).LIZ);
            map.put("uid", iMUser.getUid());
            ((AbstractC20613715ee) aLambdaS31S1400000_42.l4).LIZ(new C20528315Eg(map), (XBridgeMethod.Callback) aLambdaS31S1400000_42.l1, (XBridgePlatformType) aLambdaS31S1400000_42.l3);
        } else {
            AbstractC20613715ee abstractC20613715ee = (AbstractC20613715ee) aLambdaS31S1400000_42.l4;
            XBridgeMethod.Callback callback = (XBridgeMethod.Callback) aLambdaS31S1400000_42.l1;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("status", -1);
            abstractC20613715ee.onFailure(callback, 0, "get real uid is null", linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS31S1400000_42 aLambdaS31S1400000_42, Object obj) {
        String curUserId;
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DownloadMutiPicHelper downloadMutiPicHelper = (DownloadMutiPicHelper) aLambdaS31S1400000_42.l4;
        MultiImageSelectionDialog multiImageSelectionDialog = (MultiImageSelectionDialog) aLambdaS31S1400000_42.l3;
        Aweme aweme = (Aweme) aLambdaS31S1400000_42.l2;
        ArrayList arrayList = new ArrayList();
        List<ImageUrlStruct> imageUrlsFromAweme = multiImageSelectionDialog.getImageUrlsFromAweme(aweme);
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            int iIndexOf = imageUrlsFromAweme.indexOf(it2.next());
            if (iIndexOf >= 0) {
                arrayList.add(Integer.valueOf(iIndexOf + 1));
            }
        }
        Integer[] numArr = (Integer[]) arrayList.toArray(new Integer[0]);
        String string = JsonDslUtilKt.jsonArray(Arrays.copyOf(numArr, numArr.length)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        downloadMutiPicHelper.LJIIJJI("download_rank", string);
        DownloadMutiPicHelper downloadMutiPicHelper2 = (DownloadMutiPicHelper) aLambdaS31S1400000_42.l4;
        MultiImageSelectionDialog multiImageSelectionDialog2 = (MultiImageSelectionDialog) aLambdaS31S1400000_42.l3;
        Activity activity = (Activity) aLambdaS31S1400000_42.l1;
        downloadMutiPicHelper2.getClass();
        DownloadMutiPicHelper.LJIIIZ(multiImageSelectionDialog2, activity);
        ((DownloadMutiPicHelper) aLambdaS31S1400000_42.l4).LJ.put("pic_ratio", AwemeUtilKt.LJII(it));
        Aweme aweme2 = (Aweme) aLambdaS31S1400000_42.l2;
        String str = aLambdaS31S1400000_42.s0;
        String str2 = ((DownloadMutiPicHelper) aLambdaS31S1400000_42.l4).LIZLLL;
        C562730LvQ c562730LvQ = C1994307ko.b;
        Activity activity2 = (Activity) aLambdaS31S1400000_42.l1;
        c562730LvQ.getClass();
        C1072300dtx.LIZIZ(0, aweme2, str, str2, C562730LvQ.LIZ(activity2).getFromGroupId(), ((DownloadMutiPicHelper) aLambdaS31S1400000_42.l4).LJ);
        C20726215wn c20726215wn = new C20726215wn();
        String authorUid = ((Aweme) aLambdaS31S1400000_42.l2).getAuthorUid();
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null) {
            curUserId = iAccountUserServiceUserService.getCurUserId();
        } else {
            curUserId = null;
        }
        c20726215wn.LJFF = TextUtils.equals(authorUid, curUserId);
        DownloadMutiPicHelper downloadMutiPicHelper3 = (DownloadMutiPicHelper) aLambdaS31S1400000_42.l4;
        downloadMutiPicHelper3.LIZJ(1, (Activity) aLambdaS31S1400000_42.l1, (Aweme) aLambdaS31S1400000_42.l2, downloadMutiPicHelper3.LJFF, null, c20726215wn, aLambdaS31S1400000_42.s0, it, true, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS31S1400000_42 r5, java.lang.Object r6) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS31S1400000_42.invoke$3(kotlin.jvm.internal.ALambdaS31S1400000_42, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S1400000_42(String str, AbstractC20613715ee abstractC20613715ee, XBridgeMethod.Callback callback, C20528315Eg c20528315Eg, XBridgePlatformType xBridgePlatformType, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l4 = abstractC20613715ee;
        this.l1 = callback;
        this.l2 = c20528315Eg;
        this.l3 = xBridgePlatformType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S1400000_42(SchemaInfo schemaInfo, String str, ActionBarMiniSchemaCommonChannel actionBarMiniSchemaCommonChannel, Context context, PopupToast popupToast, int i) {
        super(1);
        this.$t = i;
        this.l3 = schemaInfo;
        this.s0 = str;
        this.l4 = actionBarMiniSchemaCommonChannel;
        this.l1 = context;
        this.l2 = popupToast;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S1400000_42(DownloadMutiPicHelper downloadMutiPicHelper, MultiImageSelectionDialog multiImageSelectionDialog, Activity activity, Aweme aweme, String str, int i) {
        super(1);
        this.$t = i;
        this.l4 = downloadMutiPicHelper;
        this.l3 = multiImageSelectionDialog;
        this.l1 = activity;
        this.l2 = aweme;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS31S1400000_42(C16MP c16mp, C16MP c16mp2, String str, DetailEnterPage detailEnterPage, Map<String, String> map, Map<String, String> map2) {
        super(1);
        this.$t = map2;
        this.l1 = c16mp;
        this.s0 = c16mp2;
        this.l2 = str;
        this.l3 = detailEnterPage;
        this.l4 = map;
    }
}
