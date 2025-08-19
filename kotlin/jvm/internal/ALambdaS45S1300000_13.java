package kotlin.jvm.internal;

import X.C1729700v0H;
import X.C1740710vI2;
import X.C20553215Nv;
import X.C550950LcQ;
import X.C552500Lev;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NameCellLogic;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.FriendWidgetInfoManager;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.IMWidgetManager;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.streak.model.WidgetFriendInfoResponse;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene;
import com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene$show$2$2$1;
import com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene$show$2$2$2;
import com.ss.android.ugc.gamora.editor.image.ui.MultiImageSelectionDialog;
import com.ss.android.ugc.gamora.editor.image.ui.SelectionItemMode;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes6.dex */
public class ALambdaS45S1300000_13 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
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
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS45S1300000_13 aLambdaS45S1300000_13, Object obj) {
        IMMember it = (IMMember) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Ref.ObjectRef) aLambdaS45S1300000_13.l2).element = C1729700v0H.LJIIJJI(it, aLambdaS45S1300000_13.s0);
        if (((Ref.BooleanRef) aLambdaS45S1300000_13.l1).element) {
            ((NameCellLogic) aLambdaS45S1300000_13.l3).setState(new ALambdaS897S0100000_13((Ref.ObjectRef) aLambdaS45S1300000_13.l2, 223));
        }
        ((NameCellLogic) aLambdaS45S1300000_13.l3).mWaitRefreshUid = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS45S1300000_13 aLambdaS45S1300000_13, Object obj) {
        String editPath;
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MultiImageSelectionDialog multiImageSelectionDialog = (MultiImageSelectionDialog) aLambdaS45S1300000_13.l2;
        ImageEditingRootScene imageEditingRootScene = (ImageEditingRootScene) aLambdaS45S1300000_13.l3;
        int i = imageEditingRootScene.q;
        List<ImageEditBean> imageAlbumItems = imageEditingRootScene.LLLIIL().getImageAlbumData().getImageAlbumItems();
        IntRange intRange = (IntRange) aLambdaS45S1300000_13.l1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageAlbumItems, 10));
        int i2 = 0;
        for (Object obj2 : imageAlbumItems) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ImageEditBean imageEditBean = (ImageEditBean) obj2;
            int first = intRange.getFirst();
            if (i2 <= intRange.getLast() && first <= i2) {
                editPath = (String) it.get(i2 - intRange.getFirst());
            } else {
                editPath = imageEditBean.getEditPath();
            }
            arrayList.add(new C550950LcQ(editPath, SelectionItemMode.PHOTO, -1));
            i2 = i3;
        }
        multiImageSelectionDialog.show(i, arrayList, CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(((ImageEditingRootScene) aLambdaS45S1300000_13.l3).C)), aLambdaS45S1300000_13.s0);
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
        IntRange intRange2 = (IntRange) aLambdaS45S1300000_13.l1;
        ImageEditingRootScene imageEditingRootScene2 = (ImageEditingRootScene) aLambdaS45S1300000_13.l3;
        MultiImageSelectionDialog multiImageSelectionDialog2 = (MultiImageSelectionDialog) aLambdaS45S1300000_13.l2;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new ImageEditingRootScene$show$2$2$1(intRange2, imageEditingRootScene2, multiImageSelectionDialog2, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new ImageEditingRootScene$show$2$2$2(intRange2, imageEditingRootScene2, multiImageSelectionDialog2, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS45S1300000_13 aLambdaS45S1300000_13, Object obj) {
        String str;
        Integer numLJIJI;
        Integer numLJIJI2;
        Integer numLJIJI3;
        String strLJIIIIZZ;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        WidgetFriendInfoResponse widgetFriendInfoResponse = (WidgetFriendInfoResponse) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchWidgetFriendInfo success:secUidList=");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS45S1300000_13.l2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        sb.append(", ");
        sb.append(aLambdaS45S1300000_13.s0);
        sb.append(", logId=");
        if (widgetFriendInfoResponse != null && (serverTimeExtra = widgetFriendInfoResponse.extra) != null) {
            str = serverTimeExtra.logid;
        } else {
            str = null;
        }
        sb.append(str);
        IMLog.i(StringBuilderCache.release(sb));
        List<C552500Lev> data = widgetFriendInfoResponse.getData();
        if (data != null && !data.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List<C552500Lev> data2 = widgetFriendInfoResponse.getData();
            if (data2 != null) {
                for (C552500Lev c552500Lev : data2) {
                    c552500Lev.getClass();
                    String strLJIIZILJ = c552500Lev.LJIIZILJ();
                    if (strLJIIZILJ == null) {
                        strLJIIZILJ = "";
                    }
                    linkedHashMap.put(strLJIIZILJ, c552500Lev);
                }
            }
            Map map = (Map) aLambdaS45S1300000_13.l1;
            final FriendWidgetInfoManager friendWidgetInfoManager = (FriendWidgetInfoManager) aLambdaS45S1300000_13.l3;
            final String str2 = aLambdaS45S1300000_13.s0;
            for (Map.Entry entry : map.entrySet()) {
                final int iIntValue = ((Number) entry.getKey()).intValue();
                final C552500Lev c552500Lev2 = (C552500Lev) linkedHashMap.get(entry.getValue());
                if (c552500Lev2 != null) {
                    Integer numLJIJI4 = c552500Lev2.LJIJI();
                    if ((numLJIJI4 != null && numLJIJI4.intValue() == 1) || (((numLJIJI = c552500Lev2.LJIJI()) != null && numLJIJI.intValue() == 2) || (((numLJIJI2 = c552500Lev2.LJIJI()) != null && numLJIJI2.intValue() == 4) || ((numLJIJI3 = c552500Lev2.LJIJI()) != null && numLJIJI3.intValue() == 5)))) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("fetchWidgetFriendInfo success_type12, secUid=");
                        sb2.append(c552500Lev2.LJIIZILJ());
                        sb2.append(", type=");
                        sb2.append(c552500Lev2.LJIJI());
                        sb2.append(", wid=");
                        sb2.append(iIntValue);
                        IMLog.i(StringBuilderCache.release(sb2));
                        Integer numLJIJI5 = c552500Lev2.LJIJI();
                        if (numLJIJI5 != null && numLJIJI5.intValue() == 2 && ((strLJIIIIZZ = C20553215Nv.LIZIZ.LJJIII().LJIIIIZZ(c552500Lev2.LJIJI(), c552500Lev2.LJFF(), c552500Lev2.LJIIJ(), c552500Lev2.LJIIIZ())) == null || strLJIIIIZZ.length() == 0)) {
                            friendWidgetInfoManager.getClass();
                            String strLJIIZILJ2 = c552500Lev2.LJIIZILJ();
                            if (strLJIIZILJ2 != null) {
                                friendWidgetInfoManager.LIZIZ.put(strLJIIZILJ2, c552500Lev2);
                            }
                            IMWidgetManager iMWidgetManager = IMWidgetManager.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(str2);
                            sb3.append("_fetch_success_type2_no_url");
                            iMWidgetManager.LIZJ(iIntValue, StringBuilderCache.release(sb3));
                        } else {
                            friendWidgetInfoManager.getClass();
                            final String strLJIIIIZZ2 = C20553215Nv.LIZIZ.LJJIII().LJIIIIZZ(c552500Lev2.LJIJI(), c552500Lev2.LJFF(), c552500Lev2.LJIIJ(), c552500Lev2.LJIIIZ());
                            if (strLJIIIIZZ2 != null && strLJIIIIZZ2.length() != 0) {
                                LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load(strLJIIIIZZ2);
                                lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.with(C1740710vI2.LIZJ());
                                lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.bitmapConfig(Bitmap.Config.ARGB_8888);
                                lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.LJJIIZI = ThreadPoolHelper.getBackgroundExecutor();
                                lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.loadBitmap(new ImageLoadListener() { // from class: X.0Lf5
                                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                    public final void onProgress(float f) {
                                    }

                                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                    public final void onCanceled() {
                                        Integer numLJIJI6 = c552500Lev2.LJIJI();
                                        if (numLJIJI6 != null && numLJIJI6.intValue() == 2) {
                                            c552500Lev2.LJIL(1);
                                        }
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("makeBitmapFetchTask: url=");
                                        sb4.append(strLJIIIIZZ2);
                                        sb4.append(", cancel");
                                        IMLog.i(StringBuilderCache.release(sb4));
                                    }

                                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                    public final void onFailed(Throwable th) {
                                        String message;
                                        Integer numLJIJI6 = c552500Lev2.LJIJI();
                                        if (numLJIJI6 != null && numLJIJI6.intValue() == 2) {
                                            c552500Lev2.LJIL(1);
                                        }
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("makeBitmapFetchTask:type=");
                                        sb4.append(c552500Lev2.LJIJI());
                                        sb4.append("，url=");
                                        sb4.append(strLJIIIIZZ2);
                                        sb4.append(", ");
                                        if (th != null) {
                                            message = th.getMessage();
                                        } else {
                                            message = null;
                                        }
                                        sb4.append(message);
                                        sb4.append(", mainThread=");
                                        sb4.append(ThreadMethodProxy.currentThread().getName());
                                        IMLog.LIZJ(StringBuilderCache.release(sb4));
                                    }

                                    /* JADX WARN: Removed duplicated region for block: B:42:0x00d6 A[Catch: all -> 0x01fe, TryCatch #0 {all -> 0x01fe, blocks: (B:3:0x0027, B:5:0x0031, B:30:0x0090, B:32:0x0098, B:33:0x009c, B:35:0x00a0, B:37:0x00a8, B:38:0x00ae, B:40:0x00ba, B:44:0x00de, B:46:0x00ec, B:47:0x00f4, B:49:0x00fa, B:51:0x0102, B:54:0x010a, B:56:0x0131, B:57:0x0152, B:59:0x0158, B:61:0x015e, B:62:0x0162, B:42:0x00d6, B:63:0x016b, B:65:0x0173, B:67:0x017b, B:69:0x0181, B:83:0x01de, B:85:0x01e6, B:87:0x01ec, B:90:0x01f3, B:74:0x0197, B:76:0x01a8, B:78:0x01b5, B:80:0x01bb, B:81:0x01bf, B:71:0x0187, B:73:0x018f, B:7:0x0037, B:9:0x003f, B:11:0x0046, B:13:0x004e, B:16:0x0056, B:18:0x005e, B:21:0x0067, B:23:0x006f, B:24:0x0077, B:26:0x007f, B:28:0x0083), top: B:102:0x0027 }] */
                                    /* JADX WARN: Removed duplicated region for block: B:44:0x00de A[Catch: all -> 0x01fe, PHI: r0
                                      0x00de: PHI (r0v67 java.lang.Integer) = (r0v66 java.lang.Integer), (r0v95 java.lang.Integer) binds: [B:43:0x00dc, B:41:0x00d4] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x01fe, blocks: (B:3:0x0027, B:5:0x0031, B:30:0x0090, B:32:0x0098, B:33:0x009c, B:35:0x00a0, B:37:0x00a8, B:38:0x00ae, B:40:0x00ba, B:44:0x00de, B:46:0x00ec, B:47:0x00f4, B:49:0x00fa, B:51:0x0102, B:54:0x010a, B:56:0x0131, B:57:0x0152, B:59:0x0158, B:61:0x015e, B:62:0x0162, B:42:0x00d6, B:63:0x016b, B:65:0x0173, B:67:0x017b, B:69:0x0181, B:83:0x01de, B:85:0x01e6, B:87:0x01ec, B:90:0x01f3, B:74:0x0197, B:76:0x01a8, B:78:0x01b5, B:80:0x01bb, B:81:0x01bf, B:71:0x0187, B:73:0x018f, B:7:0x0037, B:9:0x003f, B:11:0x0046, B:13:0x004e, B:16:0x0056, B:18:0x005e, B:21:0x0067, B:23:0x006f, B:24:0x0077, B:26:0x007f, B:28:0x0083), top: B:102:0x0027 }] */
                                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct add '--show-bad-code' argument
                                    */
                                    public final void onCompleted(android.graphics.Bitmap r13) {
                                        /*
                                            Method dump skipped, instructions count: 595
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: X.C552600Lf5.onCompleted(android.graphics.Bitmap):void");
                                    }
                                });
                            } else {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("generateBitmapAndInvokeCallback skip, url=null, ");
                                sb4.append(c552500Lev2.LJIIZILJ());
                                sb4.append(", ");
                                sb4.append(c552500Lev2.LJIJI());
                                sb4.append(", ");
                                sb4.append(c552500Lev2.LJFF());
                                sb4.append(", ");
                                sb4.append(c552500Lev2.LJIIJ());
                                sb4.append(", ");
                                sb4.append(c552500Lev2.LJIIIZ());
                                IMLog.i(StringBuilderCache.release(sb4));
                            }
                        }
                    } else {
                        friendWidgetInfoManager.getClass();
                        String strLJIIZILJ3 = c552500Lev2.LJIIZILJ();
                        if (strLJIIZILJ3 != null) {
                            friendWidgetInfoManager.LIZIZ.put(strLJIIZILJ3, c552500Lev2);
                        }
                        IMWidgetManager iMWidgetManager2 = IMWidgetManager.LIZ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(str2);
                        sb5.append("_fetch_success_but_type_not12");
                        iMWidgetManager2.LIZJ(iIntValue, StringBuilderCache.release(sb5));
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("fetchWidgetFriendInfo,fetch_success_but_type_not12, secUid=");
                        sb6.append(c552500Lev2.LJIIZILJ());
                        sb6.append(", type=");
                        sb6.append(c552500Lev2.LJIJI());
                        sb6.append(", wid=");
                        sb6.append(iIntValue);
                        IMLog.i(StringBuilderCache.release(sb6));
                    }
                } else {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("fetchWidgetFriendInfo success_but_info_is_null, secUid=");
                    sb7.append(iIntValue);
                    sb7.append(", type=");
                    sb7.append((String) entry.getValue());
                    IMLog.LIZJ(StringBuilderCache.release(sb7));
                }
            }
        } else {
            IMWidgetManager iMWidgetManager3 = IMWidgetManager.LIZ;
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(aLambdaS45S1300000_13.s0);
            sb8.append("_fetch_empty");
            iMWidgetManager3.LIZ(StringBuilderCache.release(sb8));
        }
        ((FriendWidgetInfoManager) aLambdaS45S1300000_13.l3).LJFF.getAndSet(false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS45S1300000_13(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, String str, Ref.BooleanRef booleanRef, NameCellLogic nameCellLogic) {
        super(1);
        this.$t = nameCellLogic;
        this.l2 = objectRef;
        this.s0 = objectRef2;
        this.l1 = str;
        this.l3 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S1300000_13(MultiImageSelectionDialog multiImageSelectionDialog, ImageEditingRootScene imageEditingRootScene, String str, IntRange intRange, int i) {
        super(1);
        this.$t = i;
        this.l2 = multiImageSelectionDialog;
        this.l3 = imageEditingRootScene;
        this.s0 = str;
        this.l1 = intRange;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS45S1300000_13(List list, List<String> list2, String str, Map<Integer, String> map, FriendWidgetInfoManager friendWidgetInfoManager) {
        super(1);
        this.$t = friendWidgetInfoManager;
        this.l2 = list;
        this.s0 = list2;
        this.l1 = str;
        this.l3 = map;
    }
}
