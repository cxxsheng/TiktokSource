package com.ss.android.ugc.aweme.closefriends.feed.service;

import X.C0G0D;
import X.C112J;
import X.C112K;
import X.C1402420mUP;
import X.C1404810mYG;
import X.C1405770mZo;
import X.C1733260v61;
import X.C1752380var;
import X.C1788920wXn;
import X.C1848030y58;
import X.C21629519e6;
import X.C2226908hE;
import X.C959770ayS;
import X.C963800b4x;
import X.InterfaceC1023300ccv;
import X.InterfaceC1658650t9g;
import X.InterfaceC1733310v66;
import X.InterfaceC1854150yF0;
import X.InterfaceC972670bJG;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService;
import com.bytedance.alligator.tools.now.camera.editor.NowCameraCompileServiceImpl;
import com.bytedance.alligator.tools.now.camera.enums.DualPosition;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.core.listener.ImageDownloadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.closefriends.aggregation.model.MomentAggregationRepo;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentTabState;
import com.ss.android.ugc.aweme.closefriends.doublecamera.controller.DoubleCameraController;
import com.ss.android.ugc.aweme.closefriends.popview.CloseFriendsFeedTrigger;
import com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.UIParams;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.NowPostInfo;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes24.dex */
public final class CloseFriendsFeedBaseServiceImpl implements ICloseFriendsFeedBaseService {
    public static volatile CloseFriendsFeedBaseServiceImpl LIZ;

    public static CloseFriendsFeedBaseServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (CloseFriendsFeedBaseServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CloseFriendsFeedBaseServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final InterfaceC972670bJG LJIIJ() {
        return C1788920wXn.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final InterfaceC1658650t9g LJIILIIL() {
        return C1404810mYG.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final void LJ() {
        MomentService.INSTANCE.LJJJJL(false);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final Object LJIIIZ() {
        return new InterfaceC1023300ccv() { // from class: X.0mV4
            public static final /* synthetic */ int LIZ = 0;

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
            @Override // X.InterfaceC1023300ccv
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.ss.android.ugc.aweme.feed.model.Aweme LIZ(X.C1023970ce0 r4, com.ss.android.ugc.aweme.feed.model.Aweme r5) {
                /*
                    r3 = this;
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    boolean r0 = X.C21629519e6.LJIJJ(r5)
                    if (r0 == 0) goto L10
                    if (r5 == 0) goto L10
                    X.C1404970mYW.LIZLLL(r5)
                L10:
                    boolean r0 = X.C21629519e6.LJJIL(r5)
                    if (r0 == 0) goto L17
                    return r5
                L17:
                    java.lang.String r1 = r4.LIZIZ
                    if (r1 == 0) goto L22
                    int r0 = r1.hashCode()
                    switch(r0) {
                        case -1289597002: goto L59;
                        case -562830579: goto L47;
                        case 3052376: goto L3e;
                        case 788469009: goto L35;
                        case 809483594: goto L2c;
                        case 1691937916: goto L23;
                        default: goto L22;
                    }
                L22:
                    return r5
                L23:
                    java.lang.String r0 = "homepage_hot"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L62
                    return r5
                L2c:
                    java.lang.String r0 = "others_homepage"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L50
                    return r5
                L35:
                    java.lang.String r0 = "close_friends_moment"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L62
                    return r5
                L3e:
                    java.lang.String r0 = "chat"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L62
                    return r5
                L47:
                    java.lang.String r0 = "personal_homepage"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L50
                    return r5
                L50:
                    X.1FjH r0 = X.C2319041FjH.LIZIZ
                    boolean r0 = r0.LJIIJ()
                    if (r0 != 0) goto L62
                    return r5
                L59:
                    java.lang.String r0 = "homepage_familiar"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L62
                    return r5
                L62:
                    com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService r2 = com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService.INSTANCE
                    com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService r1 = r2.getFamiliarStoryService()
                    java.lang.String r0 = r4.LIZIZ
                    boolean r0 = r1.LJFF(r0)
                    if (r0 != 0) goto L7d
                    com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService r1 = r2.getFamiliarStoryService()
                    java.lang.String r0 = r4.LIZIZ
                    boolean r0 = r1.LJIIIIZZ(r0)
                    if (r0 != 0) goto L7d
                    return r5
                L7d:
                    boolean r0 = r4.LIZJ
                    if (r0 != 0) goto L82
                    return r5
                L82:
                    X.C1405770mZo.LIZ(r5)
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1402830mV4.LIZ(X.0ce0, com.ss.android.ugc.aweme.feed.model.Aweme):com.ss.android.ugc.aweme.feed.model.Aweme");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final Aweme LJIILL(Aweme aweme) {
        C1405770mZo.LIZ(aweme);
        return aweme;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final boolean LJIILLIIL(Aweme aweme) {
        return C21629519e6.LJIJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final boolean LIZIZ(Aweme aweme) {
        if (aweme != null) {
            return C1402420mUP.LJFF(aweme);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final boolean LJIILJJIL(Aweme aweme) {
        if (aweme != null) {
            return C1402420mUP.LJFF(aweme);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final boolean LJIIIIZZ(Aweme aweme) {
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (!privacyPermissionService.LJJIJIL(aweme)) {
            if (LJIILLIIL(aweme) && !privacyPermissionService.LJFF(aweme)) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final boolean LJIIL(Aweme aweme) {
        if (LJIILLIIL(aweme) && !FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LIZJ()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final void LJII(final Activity activity, final Aweme aweme, String str) {
        C2226908hE c2226908hE;
        ImageUrlStruct imageUrlStruct;
        NowPostInfo nowPostInfo;
        Uri uri;
        Uri uri2;
        C963800b4x c963800b4x;
        final DualPosition dualPosition;
        List<String> urlList;
        String str2;
        List<String> urlList2;
        String str3;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (aweme == null) {
            return;
        }
        if (LIZIZ(aweme) && LIZIZ(aweme) && C21629519e6.LJIL(aweme) && (nowPostInfo = aweme.nowPostInfo) != null) {
            UrlModel urlModel = nowPostInfo.frontImage;
            if (urlModel == null || (urlList2 = urlModel.getUrlList()) == null || (str3 = urlList2.get(0)) == null || (uri = Uri.parse(str3)) == null) {
                uri = Uri.EMPTY;
            }
            UrlModel urlModel2 = nowPostInfo.backImage;
            if (urlModel2 == null || (urlList = urlModel2.getUrlList()) == null || (str2 = urlList.get(0)) == null || (uri2 = Uri.parse(str2)) == null) {
                uri2 = Uri.EMPTY;
            }
            if (str != null) {
                Map<String, C963800b4x> map = DoubleCameraController.LIZIZ;
                String aid = aweme.getAid();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("_scene_");
                sb.append(str);
                c963800b4x = DoubleCameraController.LIZJ(aid, StringBuilderCache.release(sb));
            } else {
                c963800b4x = new C963800b4x(0);
            }
            aweme.getCreateTime();
            final Function0 function0 = null;
            final Ref.IntRef intRef = new Ref.IntRef();
            final boolean zAreEqual = Intrinsics.areEqual(c963800b4x.LIZIZ, Boolean.TRUE);
            Integer num = c963800b4x.LIZ;
            if (num != null && num.intValue() == 0) {
                dualPosition = DualPosition.LeftTop;
            } else {
                dualPosition = DualPosition.RightTop;
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(uri);
            lightenImageRequestBuilderLoad.with(activity);
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0mV5
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    Bitmap bitmap2;
                    IExternalService iExternalService;
                    ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
                    INowCameraComponentService nowComponentService;
                    Ref.IntRef intRef2 = intRef;
                    int i = intRef2.element + 1;
                    intRef2.element = i;
                    if (zAreEqual) {
                        objectRef.element = bitmap;
                    } else {
                        objectRef2.element = bitmap;
                    }
                    if (i == 2 && (bitmap2 = objectRef2.element) != null) {
                        Ref.ObjectRef<Bitmap> objectRef3 = objectRef;
                        Context context = activity;
                        DualPosition dualPosition2 = dualPosition;
                        Function0<Unit> function02 = function0;
                        Bitmap bitmap3 = objectRef3.element;
                        if (bitmap3 != null && (iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class)) != null && (iCloseFriendsExternalServiceCloseFriendsExternalService = iExternalService.closeFriendsExternalService()) != null && (nowComponentService = iCloseFriendsExternalServiceCloseFriendsExternalService.getNowComponentService()) != null) {
                            nowComponentService.LJ();
                            NowCameraCompileServiceImpl.LIZ.LIZ(context, bitmap2, bitmap3, dualPosition2, true, function02);
                        }
                    }
                }
            });
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(uri2);
            lightenImageRequestBuilderLoad2.with(activity);
            final DualPosition dualPosition2 = dualPosition;
            lightenImageRequestBuilderLoad2.loadBitmap(new DummyImageLoadListener() { // from class: X.0mV6
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    Bitmap bitmap2;
                    IExternalService iExternalService;
                    ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
                    INowCameraComponentService nowComponentService;
                    Ref.IntRef intRef2 = intRef;
                    int i = intRef2.element + 1;
                    intRef2.element = i;
                    if (zAreEqual) {
                        objectRef2.element = bitmap;
                    } else {
                        objectRef.element = bitmap;
                    }
                    if (i == 2 && (bitmap2 = objectRef2.element) != null) {
                        Ref.ObjectRef<Bitmap> objectRef3 = objectRef;
                        Context context = activity;
                        DualPosition dualPosition3 = dualPosition2;
                        Function0<Unit> function02 = function0;
                        Bitmap bitmap3 = objectRef3.element;
                        if (bitmap3 != null && (iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class)) != null && (iCloseFriendsExternalServiceCloseFriendsExternalService = iExternalService.closeFriendsExternalService()) != null && (nowComponentService = iCloseFriendsExternalServiceCloseFriendsExternalService.getNowComponentService()) != null) {
                            nowComponentService.LJ();
                            NowCameraCompileServiceImpl.LIZ.LIZ(context, bitmap2, bitmap3, dualPosition3, true, function02);
                        }
                    }
                }
            });
        }
        if (C21629519e6.LJIL(aweme)) {
            String str4 = null;
            if (C0G0D.LIZIZ(aweme.images).size() <= 0) {
                ALog.e("MomentDownload", "ImageList Empty");
                return;
            }
            List<ImageUrlStruct> list = aweme.images;
            if (list != null && (imageUrlStruct = list.get(0)) != null) {
                List<String> list2 = imageUrlStruct.urlList;
                if (list2 != null && !list2.isEmpty()) {
                    List<String> list3 = imageUrlStruct.urlList;
                    if (list3 != null) {
                        str4 = list3.get(0);
                    }
                    c2226908hE = new C2226908hE(str4, imageUrlStruct.urlList);
                } else {
                    c2226908hE = new C2226908hE(imageUrlStruct.uri, imageUrlStruct.urlList);
                }
            } else {
                c2226908hE = new C2226908hE("", CollectionsKt__CollectionsKt.emptyList());
            }
            Pair pair = TuplesKt.to(c2226908hE.LIZ, c2226908hE);
            if (pair == null) {
                return;
            }
            Object first = pair.getFirst();
            Object urlModel3 = pair.getSecond();
            Intrinsics.checkNotNullParameter(urlModel3, "urlModel");
            LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(first);
            lightenImageRequestBuilderLoad3.with(activity);
            lightenImageRequestBuilderLoad3.download(new ImageDownloadListener() { // from class: com.ss.android.ugc.aweme.closefriends.CloseFriendsUtil$downloadImageAndProcess$1
                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onCanceled() {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onProgress(float f) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onFailed(Throwable th) {
                    Context context = activity;
                    Intrinsics.checkNotNullParameter(context, "context");
                    String string = context.getString(R.string.__res_0x7f112d29);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    DuxToast.showText(context, string, 17, 0, 0, -1, 0);
                }

                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onCompleted(File file) {
                    String path = null;
                    INowCameraComponentService nowComponentService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).closeFriendsExternalService().getNowComponentService();
                    Context context = activity;
                    String str5 = aweme.cameraFilterId;
                    if (file != null) {
                        path = file.getPath();
                    }
                    nowComponentService.saveLocalMomentToAlbumAsync(context, str5, path, null, true, new ALambdaS888S0100000_4(activity, 153));
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final Object LJFF(int i, int i2, int i3, Aweme aweme, String enterFrom) {
        int total;
        StoryGroupStruct storyGroup;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (aweme != null && (storyGroup = aweme.getStoryGroup()) != null) {
            total = storyGroup.getTotal();
        } else {
            total = 0;
        }
        return new MomentAggregationRepo(aweme, enterFrom, new C959770ayS(total, i2));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final void LJIIJJI(Context context, LifecycleOwner lifecycleOwner, Function0<Bundle> function0, Function0<? extends Function1<? super Boolean, ? extends DialogFragment>> function02, Function0<? extends Function1<? super MomentTabState, Unit>> function03) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        PopViewManager.LJIIIIZZ(lifecycleOwner, new String[]{"CloseFriendsFeedTrigger"}, new ALambdaS843S0100000_12(function0, (Function0<Unit>) 61));
        PopViewManager.LJIIIIZZ(lifecycleOwner, new String[]{"CloseFriendsGuideInvite"}, new ALambdaS835S0100000_4(function02, (Function0<? extends JSONObject>) 158));
        PopViewManager.LJIIIIZZ(lifecycleOwner, new String[]{"moment_scroll_to_camera"}, new ALambdaS854S0100000_23((Function0) function03, 297));
        PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, context, lifecycleOwner), CloseFriendsFeedTrigger.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.ICloseFriendsFeedBaseService
    public final void LJI(FragmentActivity fragmentActivity, Aweme aweme, SimpleImShareCallback simpleImShareCallback, Map<String, String> map, Bundle bundle) {
        User author;
        IMUser iMUserFromUser;
        IIMService iIMService;
        InterfaceC1854150yF0 feedService;
        UIParams uIParamsLJIIIZ;
        InterfaceC1733310v66 interfaceC1733310v66LJZL;
        String string;
        String str;
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        if (aweme == null || (author = aweme.getAuthor()) == null || (iMUserFromUser = IMUser.Companion.fromUser(author)) == null || (iIMService = IMProxy.get()) == null || (feedService = iIMService.getFeedService()) == null || (uIParamsLJIIIZ = feedService.LJIIIZ(author)) == null || (interfaceC1733310v66LJZL = IMProxy.get().getShareService().LJZL(1)) == null) {
            return;
        }
        IExternalShareService shareService = IMProxy.get().getShareService();
        C1848030y58 c1848030y58 = new C1848030y58(aweme, uIParamsLJIIIZ, new C1752380var(interfaceC1733310v66LJZL, 1, 1));
        HashMap map2 = (HashMap) map;
        map2.put("enter_method", "close_friends_moment_reply");
        map2.put(PushMessageHelper.MESSAGE_TYPE, "ref_message");
        User author2 = aweme.getAuthor();
        if (author2 == null || (string = Integer.valueOf(author2.getFollowStatus()).toString()) == null) {
            string = "";
        }
        map2.put("relation_tag", string);
        String strLJI = C21629519e6.LJI(aweme);
        Intrinsics.checkNotNullExpressionValue(strLJI, "getCloseFriendsMomentType(...)");
        map2.put("moment_type", strLJI);
        if (aweme.original == 0) {
            str = "upload";
        } else {
            str = "shoot";
        }
        map2.put("content_source", str);
        c1848030y58.LJFF = map;
        c1848030y58.LJ = bundle;
        if (C21629519e6.LJJJZ(aweme)) {
            c1848030y58.LIZLLL = new C1733260v61(0, null, null, null, null, BrandService.INSTANCE.getString("{social_brand}"), null, 447);
        } else if (C21629519e6.LJJIL(aweme)) {
            if (!C21629519e6.LJIJJLI(aweme) && !C21629519e6.LJIJ(aweme)) {
                BrandService brandService = BrandService.INSTANCE;
                brandService.getClass();
                c1848030y58.LIZLLL = new C1733260v61(0, null, null, null, null, brandService.getString("{social_brand}", BrandService.LIZIZ), null, 447);
            } else {
                c1848030y58.LIZLLL = new C1733260v61(0, null, null, null, null, "喊话", null, 447);
            }
        }
        Map<String, String> map3 = c1848030y58.LJFF;
        c1848030y58.LJIIIZ = map3;
        c1848030y58.LJIIJ = map3;
        shareService.LJJLIIIJILLIZJL(fragmentActivity, c1848030y58, iMUserFromUser, simpleImShareCallback);
    }
}
