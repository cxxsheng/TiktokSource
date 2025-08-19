package com.bytedance.android.shopping.anchorv3.comment.helper;

import X.C2333608yR;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.model.response.PromotionProductCommentAppendDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentPhotoDTO;
import com.bytedance.android.ec.model.response.ShowOrderInfo;
import com.bytedance.android.ec.model.response.anchorv3.PromotionVideoInfo;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.ui.ec.widget.loading.ECLoadingDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS183S0400000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes38.dex */
public final class CommentPublishHelper {
    public static final CommentPublishHelper LIZ = new CommentPublishHelper();
    public static ECLoadingDialog LIZIZ;
    public static boolean LIZJ;

    public static String LIZIZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        return new Regex("\n").replace(str, "");
    }

    public static String LJ(CommentNodeVO commentNodeVO) {
        ShowOrderInfo showOrderInfo = commentNodeVO.getShowOrderInfo();
        if (showOrderInfo != null && showOrderInfo.getEmptyContent()) {
            return "";
        }
        return LIZIZ(commentNodeVO.getContent());
    }

    public static String LIZJ(CommentNodeVO commentNodeVO) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"order_id\":\"");
        sb.append(commentNodeVO.getOrderId());
        sb.append("\",\"show_order_source\":\"");
        sb.append(ShowOrderSource.COMMENT_LIST_SHOR_ORDER.getSource());
        sb.append("\"}");
        return StringBuilderCache.release(sb);
    }

    public static String LIZLLL(CommentNodeVO commentNodeVO) {
        String productName;
        ShowOrderInfo showOrderInfo = commentNodeVO.getShowOrderInfo();
        if (showOrderInfo == null || (productName = showOrderInfo.getProductName()) == null) {
            productName = "";
        }
        String strLJ = LJ(commentNodeVO);
        long productId = commentNodeVO.getProductId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"anchor_title\":\"");
        sb.append(productName);
        sb.append("\",\"anchor_description\":\"");
        sb.append(strLJ);
        sb.append("\",\"product_id\":\"");
        sb.append(productId);
        sb.append("\"}");
        return StringBuilderCache.release(sb);
    }

    public static void LJII(Context context) {
        if (LIZIZ == null) {
            ECLoadingDialog eCLoadingDialog = new ECLoadingDialog(context, 0);
            eCLoadingDialog.setMessage(ResourceHelper.Companion.getString(context, R.string.__res_0x7f11176a, new Object[0]));
            LIZIZ = eCLoadingDialog;
        }
        ECLoadingDialog eCLoadingDialog2 = LIZIZ;
        if (eCLoadingDialog2 != null) {
            eCLoadingDialog2.addCloseClickListener(AFLambdaS340S0000000_42.get$arr$(10));
        }
        ECLoadingDialog eCLoadingDialog3 = LIZIZ;
        if (eCLoadingDialog3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(eCLoadingDialog3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJFF(android.content.Context r11, com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO r12) throws java.text.ParseException {
        /*
            java.lang.String r7 = LJ(r12)
            int r0 = r7.length()
            r3 = 1
            r4 = 0
            if (r0 != 0) goto L39
            r10 = 1
        Ld:
            java.util.List r0 = r12.getAppendComment()
            if (r0 == 0) goto L3b
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r2 = r0.iterator()
        L1c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L3d
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.android.ec.model.response.PromotionProductCommentAppendDTO r0 = (com.bytedance.android.ec.model.response.PromotionProductCommentAppendDTO) r0
            java.lang.String r0 = r0.getContent()
            if (r0 == 0) goto L1c
            int r0 = r0.length()
            if (r0 == 0) goto L1c
            r8.add(r1)
            goto L1c
        L39:
            r10 = 0
            goto Ld
        L3b:
            r8 = 0
            goto L43
        L3d:
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto L44
        L43:
            r4 = 1
        L44:
            java.lang.String r5 = ""
            if (r4 != 0) goto L6e
            int r0 = r8.size()
            r6 = 10
            if (r0 != r3) goto La4
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r8)
            com.bytedance.android.ec.model.response.PromotionProductCommentAppendDTO r0 = (com.bytedance.android.ec.model.response.PromotionProductCommentAppendDTO) r0
            java.lang.String r0 = r0.getContent()
            java.lang.String r2 = LIZIZ(r0)
            if (r10 == 0) goto L7d
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r5)
            r0.append(r2)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r0)
        L6e:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r7)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            return r0
        L7d:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r8)
            com.bytedance.android.ec.model.response.PromotionProductCommentAppendDTO r0 = (com.bytedance.android.ec.model.response.PromotionProductCommentAppendDTO) r0
            java.lang.String r0 = r0.getCommentTime()
            if (r0 == 0) goto L8a
            r5 = r0
        L8a:
            java.lang.String r0 = r12.getCommentTime()
            java.lang.String r1 = X.C20566815Tb.LIZ(r11, r5, r0)
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r6)
            r0.append(r1)
            r0.append(r2)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            goto L6e
        La4:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            kotlin.ranges.IntRange r0 = kotlin.collections.CollectionsKt.getIndices(r8)
            java.util.Iterator r9 = r0.iterator()
        Lb1:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto Lee
            r0 = r9
            kotlin.collections.IntIterator r0 = (kotlin.collections.IntIterator) r0
            int r3 = r0.nextInt()
            java.lang.Object r2 = r8.get(r3)
            com.bytedance.android.ec.model.response.PromotionProductCommentAppendDTO r2 = (com.bytedance.android.ec.model.response.PromotionProductCommentAppendDTO) r2
            java.lang.String r1 = r2.getCommentTime()
            if (r1 != 0) goto Lcb
            r1 = r5
        Lcb:
            java.lang.String r0 = r12.getCommentTime()
            java.lang.String r1 = X.C20566815Tb.LIZ(r11, r1, r0)
            if (r3 <= 0) goto Lda
            java.lang.String r0 = "\n"
            r4.append(r0)
        Lda:
            r4.append(r1)
            com.bytedance.android.shopping.anchorv3.comment.helper.CommentPublishHelper r1 = com.bytedance.android.shopping.anchorv3.comment.helper.CommentPublishHelper.LIZ
            java.lang.String r0 = r2.getContent()
            r1.getClass()
            java.lang.String r0 = LIZIZ(r0)
            r4.append(r0)
            goto Lb1
        Lee:
            if (r10 == 0) goto Lf9
            java.lang.String r5 = r4.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            goto L6e
        Lf9:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r6)
            r0.append(r4)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            goto L6e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.comment.helper.CommentPublishHelper.LJFF(android.content.Context, com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO):java.lang.String");
    }

    public static void LJI(Context context, CommentNodeVO comment) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Fragment fragmentFindFragmentByTag;
        Intrinsics.checkNotNullParameter(comment, "comment");
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("PRODUCT_COMMENT")) != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            List<PromotionProductCommentPhotoDTO> imagesInfos = comment.getImagesInfos();
            if (imagesInfos != null) {
                ArrayList arrayList3 = new ArrayList();
                Iterator<T> it = imagesInfos.iterator();
                while (it.hasNext()) {
                    String url = ((PromotionProductCommentPhotoDTO) it.next()).getUrl();
                    if (url != null) {
                        arrayList3.add(url);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    arrayList.addAll(arrayList3);
                }
            }
            List<PromotionVideoInfo> videoInfo = comment.getVideoInfo();
            if (videoInfo != null) {
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(videoInfo, 10));
                for (PromotionVideoInfo promotionVideoInfo : videoInfo) {
                    String mainUrl = promotionVideoInfo.getMainUrl();
                    if (mainUrl.length() == 0) {
                        mainUrl = promotionVideoInfo.getBackupUrl();
                    }
                    arrayList4.add(mainUrl);
                }
                if (!arrayList4.isEmpty()) {
                    arrayList2.addAll(arrayList4);
                }
            }
            List<PromotionProductCommentAppendDTO> appendComment = comment.getAppendComment();
            if (appendComment != null) {
                for (PromotionProductCommentAppendDTO promotionProductCommentAppendDTO : appendComment) {
                    List<PromotionProductCommentPhotoDTO> photos = promotionProductCommentAppendDTO.getPhotos();
                    if (photos != null) {
                        Iterator<T> it2 = photos.iterator();
                        while (it2.hasNext()) {
                            String url2 = ((PromotionProductCommentPhotoDTO) it2.next()).getUrl();
                            if (url2 != null && url2.length() != 0) {
                                arrayList.add(url2);
                            }
                        }
                    }
                    List<PromotionVideoInfo> videos = promotionProductCommentAppendDTO.getVideos();
                    if (videos != null) {
                        for (PromotionVideoInfo promotionVideoInfo2 : videos) {
                            String mainUrl2 = promotionVideoInfo2.getMainUrl();
                            if (mainUrl2.length() == 0) {
                                mainUrl2 = promotionVideoInfo2.getBackupUrl();
                            }
                            if (mainUrl2.length() > 0) {
                                arrayList2.add(mainUrl2);
                            }
                        }
                    }
                }
            }
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("MediaCommentPublishHelper");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("publish, imageUrls: ");
            sb.append(arrayList);
            sb.append(", videoUrls: ");
            sb.append(arrayList2);
            eCLoggerTag.i(StringBuilderCache.release(sb));
            Pair pair = new Pair(arrayList, arrayList2);
            List list = (List) pair.getFirst();
            List list2 = (List) pair.getSecond();
            if (list.isEmpty() && list2.isEmpty()) {
                return;
            }
            LIZJ = false;
            if ((!list.isEmpty()) && (!list2.isEmpty())) {
                Context context2 = fragmentFindFragmentByTag.getContext();
                if (context2 != null) {
                    LJII(context2);
                    LIZ(fragmentFindFragmentByTag, list, list2, new ALambdaS183S0400000_42(list, (List<String>) list2, (List<String>) context2, (Context) comment, (CommentNodeVO) 3));
                    return;
                }
                return;
            }
            Context context3 = fragmentFindFragmentByTag.getContext();
            if (context3 != null) {
                LJII(context3);
                LIZ(fragmentFindFragmentByTag, list, list2, new ALambdaS183S0400000_42(list, (List<String>) list2, (List<String>) context3, (Context) comment, (CommentNodeVO) 2));
            }
        }
    }

    public static void LIZ(Fragment fragment, List list, List list2, Function2 function2) {
        if (fragment.getActivity() == null) {
            function2.invoke(new ArrayList(), new ArrayList());
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C2333608yR((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new C2333608yR((String) it2.next()));
        }
        Lifecycle lifecycle = fragment.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycle), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new CommentPublishHelper$downloadMedia$1(arrayList, arrayList2, function2, null), 2, null);
    }
}
