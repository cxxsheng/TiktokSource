package com.ss.android.ugc.aweme.im.business.mediaselectpage.emojiupload.colect;

import X.C0FWJ;
import X.C1740710vI2;
import X.C1741480vJH;
import X.C1741790vJm;
import X.C1741810vJo;
import X.C1743510vMY;
import X.C1743610vMi;
import X.C1745020vOz;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C473780IbF;
import X.C559630LqQ;
import X.InterfaceC1741830vJq;
import X.InterfaceC559030LpS;
import Y.ACallableS21S0301000_34;
import Y.AComparatorS76S0000000_23;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.im.platform.aweme.ug.IShareAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.experiment.ABImEmojiBadApiOpt;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMEmojiMobOpt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes29.dex */
public final class CollectToEmojiHelper implements InterfaceC1741830vJq {
    public static final Set<String> LJI = new LinkedHashSet();
    public WeakReference<Activity> LIZ;
    public final String LIZIZ;
    public Dialog LIZJ;
    public String LIZLLL;
    public int LJ;
    public int LJFF;

    public CollectToEmojiHelper() {
        String str;
        if (ABIMEmojiMobOpt.LIZ()) {
            str = "share_panel";
        } else {
            str = UGCMonitor.EVENT_COMMENT;
        }
        this.LIZIZ = str;
    }

    @Override // X.InterfaceC1741830vJq
    public final void onError(String toastMsg) {
        Intrinsics.checkNotNullParameter(toastMsg, "toastMsg");
        C1745020vOz.LIZJ(C1740710vI2.LIZJ(), toastMsg, 12);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    @Override // X.InterfaceC1741830vJq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(int r7, java.util.List r8) {
        /*
            r6 = this;
            java.lang.String r0 = "emojiList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.ref.WeakReference<android.app.Activity> r0 = r6.LIZ
            if (r0 == 0) goto L47
            java.lang.Object r5 = r0.get()
            android.content.Context r5 = (android.content.Context) r5
            if (r5 == 0) goto L47
            r4 = 1
            if (r7 == 0) goto L50
            if (r7 == r4) goto L4c
            r0 = 3
            if (r7 == r0) goto L50
            r0 = 4
            if (r7 == r0) goto L48
            r3 = 2131836579(0x7f113ea3, float:1.9306329E38)
        L1f:
            X.0LpS r2 = X.C1866710yZG.LIZLLL()
            X.0y7D r2 = (X.C1849320y7D) r2
            java.lang.String r0 = "success"
            r2.LJIL(r4, r0)
            int r1 = r6.LJ
            int r0 = r6.LJFF
            if (r1 == r0) goto L31
            r4 = 0
        L31:
            java.lang.String r0 = "all_success"
            r2.LJIL(r4, r0)
            java.lang.String r0 = "status"
            r2.LJIL(r7, r0)
            java.util.Map r1 = r2.builder()
            java.lang.String r0 = "batch_add_self_emoji"
            X.C1866710yZG.LJFF(r0, r1)
            X.C1745020vOz.LIZLLL(r5, r3)
        L47:
            return
        L48:
            r3 = 2131836578(0x7f113ea2, float:1.9306327E38)
            goto L1f
        L4c:
            r3 = 2131836573(0x7f113e9d, float:1.9306317E38)
            goto L1f
        L50:
            r3 = 2131836580(0x7f113ea4, float:1.930633E38)
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.mediaselectpage.emojiupload.colect.CollectToEmojiHelper.LIZ(int, java.util.List):void");
    }

    @Override // X.InterfaceC1741830vJq
    public final void LJIILJJIL(int i, int i2) {
        Activity activity;
        int i3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("batchAddEmoji failed!createStatusCode->");
        sb.append(i);
        sb.append(",errorCode->");
        sb.append(i2);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        WeakReference<Activity> weakReference = this.LIZ;
        if (weakReference != null && (activity = weakReference.get()) != null) {
            if (i != 1) {
                if (i != 2) {
                    i3 = R.string.__res_0x7f113e9f;
                } else {
                    i3 = R.string.__res_0x7f113e9e;
                }
            } else {
                i3 = R.string.__res_0x7f113e9d;
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIL(0, "success");
            c1849320y7D.LJIL(0, "all_success");
            c1849320y7D.LJIL(i, "status");
            C1866710yZG.LJFF("batch_add_self_emoji", c1849320y7D.builder());
            C1745020vOz.LIZIZ(activity, i3, 0, 12);
        }
    }

    public final void LIZJ(Aweme aweme, List list) {
        List<String> list2;
        Object objFirstOrNull;
        List<String> list3;
        String str;
        String strSubstring;
        String path;
        this.LJFF = list.size();
        if (((Boolean) ABImEmojiBadApiOpt.LIZ.getValue()).booleanValue()) {
            List<ImageUrlStruct> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS76S0000000_23(2));
            ArrayList arrayList = new ArrayList();
            for (ImageUrlStruct imageUrlStruct : listSortedWith) {
                String str2 = imageUrlStruct.uri;
                if (str2 != null && (list3 = imageUrlStruct.downloadUrlList) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list3)) != null) {
                    int i = imageUrlStruct.height;
                    int i2 = imageUrlStruct.width;
                    try {
                        path = Uri.parse(str).getPath();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.emojiupload.colect.col69", "gimty", "java/lang/Exception", ProfileManager.VERSION);
                        C559630LqQ.LJI(e, false, false, 14);
                    }
                    if (path != null) {
                        strSubstring = path.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) path, ".", 0, false, 6, (Object) null) + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        if (strSubstring.length() == 0) {
                            strSubstring = "jpeg";
                        }
                        C1741790vJm c1741790vJm = new C1741790vJm("", str2, str, "", i, i2, strSubstring, 128);
                        c1741790vJm.LJII = "pic_item";
                        arrayList.add(c1741790vJm);
                    } else {
                        strSubstring = "jpeg";
                        C1741790vJm c1741790vJm2 = new C1741790vJm("", str2, str, "", i, i2, strSubstring, 128);
                        c1741790vJm2.LJII = "pic_item";
                        arrayList.add(c1741790vJm2);
                    }
                }
            }
            this.LJ = arrayList.size();
            EmojiServiceProxy.get().LJIILLIIL();
            C1741480vJH c1741480vJH = C1741480vJH.LIZ;
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            c1741480vJH.LIZLLL(arrayList, aid, this);
            return;
        }
        C1743610vMi c1743610vMi = new C1743610vMi();
        ALambdaS498S0200000_25 aLambdaS498S0200000_25 = new ALambdaS498S0200000_25(this, aweme, 36);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ImageUrlStruct imageUrlStruct2 = (ImageUrlStruct) it.next();
            String str3 = imageUrlStruct2.uri;
            if (str3 != null && (list2 = imageUrlStruct2.downloadUrlList) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list2)) != null) {
                arrayList2.add(new Pair(str3, objFirstOrNull));
            }
        }
        int size = arrayList2.size();
        if (size > 0) {
            c1743610vMi.LIZLLL = new CountDownLatch(size);
            ImTask.callInBackground("CollectToEmojiDownloadTask_start", new ACallableS21S0301000_34(arrayList2, c1743610vMi, size, aLambdaS498S0200000_25, 0));
        }
    }

    @Override // X.InterfaceC1741830vJq
    public final void LIZIZ(int i, String str, C1741810vJo result) {
        String str2;
        Long lValueOf;
        Emoji emoji;
        int i2;
        int length;
        Intrinsics.checkNotNullParameter(result, "result");
        String strLIZ = C0FWJ.LIZ();
        File file = new File(strLIZ);
        if (file.exists()) {
            int iLIZIZ = (int) ((C473780IbF.LIZIZ(file) * 1.0f) / 1024);
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                length = fileArrListFiles.length;
            } else {
                length = 0;
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIL(length, "file_cnt");
            c1849320y7D.LJIL(iLIZIZ, "file_size_KB");
            C1866710yZG.LJFF("rd_cte_download_file_info_event", c1849320y7D.builder());
        }
        FileUtils.clearDir(strLIZ);
        ArrayList arrayList = new ArrayList();
        List<Integer> list = result.LJII;
        int i3 = 1;
        if (list != null) {
            int i4 = 1;
            int i5 = 0;
            for (Object obj : list) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                int iIntValue = ((Number) obj).intValue();
                i4++;
                ArrayList<Emoji> arrayList2 = result.LJFF;
                if (arrayList2 != null) {
                    emoji = (Emoji) CollectionsKt___CollectionsKt.getOrNull(arrayList2, i5);
                } else {
                    emoji = null;
                }
                if (iIntValue == 1) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                arrayList.add(new C1743510vMY(Integer.valueOf(i2), "success", emoji));
                i5 = i6;
            }
            i3 = i4;
        }
        while (true) {
            String str3 = "other_fail";
            if (i3 >= this.LJ) {
                break;
            }
            i3++;
            if (result.LJI == 4) {
                str3 = "upper_limit_fail";
            }
            arrayList.add(new C1743510vMY(null, str3, null));
        }
        while (i3 < this.LJFF) {
            arrayList.add(new C1743510vMY(null, "other_fail", null));
            i3++;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1743510vMY c1743510vMY = (C1743510vMY) it.next();
            C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D2.LJJIFFI("enter_from", this.LIZLLL);
            c1849320y7D2.LJJIFFI("emoji_type", "original");
            c1849320y7D2.LJJIFFI(Scene.SCENE_SERVICE, this.LIZIZ);
            if (ABIMEmojiMobOpt.LIZ()) {
                str2 = "click_pic_item_more_emoji";
            } else {
                str2 = "pic_pub";
            }
            c1849320y7D2.LJJIFFI("enter_method", str2);
            c1849320y7D2.LJI(c1743510vMY.LIZ, "is_new");
            c1849320y7D2.LJJIFFI("status", c1743510vMY.LIZIZ);
            c1849320y7D2.LJJIFFI("emoji_source", "pic_item");
            Emoji emoji2 = c1743510vMY.LIZJ;
            if (emoji2 != null) {
                lValueOf = Long.valueOf(emoji2.getId());
            } else {
                lValueOf = null;
            }
            c1849320y7D2.LJI(lValueOf, "emoji_id");
            C1866710yZG.LJFF("favorite_emoji_add_confirm", c1849320y7D2.builder());
        }
        if (str != null) {
            LJI.remove(str);
        }
    }

    public final void LIZLLL(Context context, Aweme aweme, String str, String str2) {
        Activity activity;
        String str3;
        List<ImageUrlStruct> listFilterImageClips;
        String str4 = str2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (aweme != null && (context instanceof Activity) && (activity = (Activity) context) != null) {
            this.LIZLLL = str;
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            String str5 = "";
            if (str == null) {
                str3 = "";
            } else {
                str3 = str;
            }
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI("enter_from", str3);
            if (str4 == null) {
                str4 = "";
            }
            c1849320y7D.LJJIFFI("enter_method", str4);
            C1866710yZG.LJFF("add_emoji_from_pub", c1849320y7D.builder());
            this.LIZ = new WeakReference<>(activity);
            String string = context.getString(R.string.__res_0x7f113d2f);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = context.getString(R.string.__res_0x7f113d2e);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            IShareAbility share = platformAbility.getShare();
            if (share != null && (listFilterImageClips = platformAbility.getPhotos().filterImageClips(aweme)) != null && !listFilterImageClips.isEmpty()) {
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                Set<String> set = LJI;
                if (set.contains(aid)) {
                    int size = listFilterImageClips.size();
                    C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D2.LJIL(size, "cnt");
                    c1849320y7D2.LJJIFFI("video_id", aid);
                    C1866710yZG.LJFF("rd_cte_repeat_download_event", c1849320y7D2.builder());
                }
                set.add(aid);
                List<ImageUrlStruct> list = aweme.images;
                if (list != null && list.size() == 1) {
                    LIZJ(aweme, listFilterImageClips);
                    return;
                }
                if (str != null) {
                    str5 = str;
                }
                this.LIZJ = share.showMultiImageSelectionDialog(activity, string, string2, str5, aweme, null, new ALambdaS475S0200000_2(this, aweme, 36));
            }
        }
    }
}
