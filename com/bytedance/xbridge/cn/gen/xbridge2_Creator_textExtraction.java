package com.bytedance.xbridge.cn.gen;

import X.AbstractC874600YCp;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.graphics.drawable.DrawableKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSlidesPhotosAlbum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.LinearGradientDraweeView;
import com.ss.android.ugc.aweme.horizon.utils.CommonHorizonUtils;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayerCore;
import com.ss.android.ugc.aweme.xsearch.photosalbum.SearchPhotosAlbumForLynx;
import com.ss.android.ugc.aweme.xsearch.video.SearchVideoForLynx;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class xbridge2_Creator_textExtraction {
    public static IDLXBridgeMethod create() {
        return new AbstractC874600YCp() { // from class: X.0Y5F
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                Aweme aweme;
                Object obj;
                Object obj2;
                View view;
                SearchPlayerCore searchPlayerCore;
                Drawable drawable;
                WeakReference<View> weakReference;
                DynamicPatch dynamicPatch;
                List<Aweme> awemeList;
                Object next;
                C0Y5I params = (C0Y5I) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(Integer.parseInt(params.getSessionId()));
                    String awemeId = params.getAwemeId();
                    Bitmap bitmap = null;
                    if (c0yd0LIZIZ != null && (dynamicPatch = c0yd0LIZIZ.LIZ) != null && (awemeList = dynamicPatch.getAwemeList()) != null) {
                        Iterator<T> it = awemeList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((Aweme) next).getAid(), awemeId)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        aweme = (Aweme) next;
                    } else {
                        aweme = null;
                    }
                    Map<String, Object> logExtra = params.getLogExtra();
                    if (logExtra != null) {
                        obj = logExtra.get("enter_from");
                    } else {
                        obj = null;
                    }
                    String str = (String) obj;
                    Map<String, Object> logExtra2 = params.getLogExtra();
                    if (logExtra2 != null) {
                        obj2 = logExtra2.get("search_params");
                    } else {
                        obj2 = null;
                    }
                    LinkedHashMap<String, String> linkedHashMap = (LinkedHashMap) obj2;
                    if (c0yd0LIZIZ != null && (weakReference = c0yd0LIZIZ.LJ) != null) {
                        view = weakReference.get();
                    } else {
                        view = null;
                    }
                    if (view instanceof SearchVideoForLynx) {
                        C1384470m1S c1384470m1S = new C1384470m1S();
                        InterfaceC872040Y2t core = ((SearchVideoForLynx) view).getCore();
                        if ((core instanceof SearchPlayerCore) && (searchPlayerCore = (SearchPlayerCore) core) != null) {
                            LinearGradientDraweeView mCoverView = ((SearchVideoForLynx) view).getMCoverView();
                            if (mCoverView != null && (drawable = mCoverView.getDrawable()) != null) {
                                bitmap = DrawableKt.toBitmap(drawable, ((SearchVideoForLynx) view).getWidth(), ((SearchVideoForLynx) view).getHeight(), Bitmap.Config.ARGB_8888);
                            }
                            c1384470m1S.LJIIIIZZ = str;
                            c1384470m1S.LJIIIZ = linkedHashMap;
                            C1384470m1S.LIZ(c1384470m1S, searchPlayerCore, aweme, null, bitmap, 4);
                            return;
                        }
                        return;
                    }
                    if (view instanceof SearchPhotosAlbumForLynx) {
                        C1384470m1S c1384470m1S2 = new C1384470m1S();
                        if (CommonHorizonUtils.INSTANCE.isHorizonSearchEnable()) {
                            C1660070tBy searchSlidesPhotosAlbumNew = ((SearchPhotosAlbumForLynx) view).getSearchSlidesPhotosAlbumNew();
                            if (searchSlidesPhotosAlbumNew != null) {
                                c1384470m1S2.LJIIIIZZ = str;
                                c1384470m1S2.LJIIIZ = linkedHashMap;
                                C1384470m1S.LIZ(c1384470m1S2, null, aweme, searchSlidesPhotosAlbumNew.LJFF(), null, 16);
                                return;
                            }
                            return;
                        }
                        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = ((SearchPhotosAlbumForLynx) view).getSearchSlidesPhotosAlbum();
                        if (searchSlidesPhotosAlbum != null) {
                            c1384470m1S2.LJIIIIZZ = str;
                            c1384470m1S2.LJIIIZ = linkedHashMap;
                            C1384470m1S.LIZ(c1384470m1S2, null, aweme, searchSlidesPhotosAlbum.LJFF(), null, 16);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xte1", "h", "java/lang/Exception", ProfileManager.VERSION);
                    C1166420gLl.LIZ(e, "XTextExtractionMethod");
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                    e.getMessage();
                }
            }
        };
    }
}
