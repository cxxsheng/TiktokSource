package com.ss.android.ugc.aweme.xsearch.photosalbum;

import X.C0Y4F;
import X.C0YAO;
import X.C0YAV;
import X.C1181120gjT;
import X.C1660070tBy;
import X.C873950YAc;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui.SlidesPhotosView;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSlidesPhotosAlbum;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.utils.CommonHorizonUtils;
import com.ss.android.ugc.aweme.search.components.model.SearchBtmInfo;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUI;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class LynxSearchPhotosAlbum extends PreloadedLynxUI<SearchPhotosAlbumForLynx> implements C0YAV {
    public static final Lazy<Set<String>> a = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(620));

    @Override // X.InterfaceC1222520hoF
    public final String searchTagName() {
        return "search-album";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final JSONObject getPlatformCustomInfo() {
        return ((SearchPhotosAlbumForLynx) getView()).getCustomInfo();
    }

    @LynxUIMethod
    public final void pause() {
        SearchPhotosAlbumForLynx searchPhotosAlbumForLynx = (SearchPhotosAlbumForLynx) this.mView;
        if (searchPhotosAlbumForLynx != null) {
            searchPhotosAlbumForLynx.LJJII();
        }
    }

    @LynxUIMethod
    public final void play() {
        SearchPhotosAlbumForLynx searchPhotosAlbumForLynx = (SearchPhotosAlbumForLynx) this.mView;
        if (searchPhotosAlbumForLynx != null) {
            searchPhotosAlbumForLynx.LJJIIJ();
        }
    }

    public LynxSearchPhotosAlbum(LynxContext lynxContext) {
        super(lynxContext);
    }

    @Override // X.InterfaceC873960YAd
    public final void tryBindSessionIdFromParent(LynxContext lynxContext) {
        C0YAO.LIZ(this, lynxContext);
    }

    @LynxProp(name = "duration")
    public final void setDuration(float f) {
        ((SearchPhotosAlbumForLynx) this.mView).setPlayClipDuration(f);
    }

    @LynxProp(name = "inital_index")
    public final void setInitalIndex(int i) {
        ((SearchPhotosAlbumForLynx) this.mView).setInitalIndex(i);
    }

    @LynxProp(name = "isplayclip")
    public final void setIsPlayClip(boolean z) {
        ((SearchPhotosAlbumForLynx) this.mView).setIsPlayClip(z);
    }

    @LynxProp(name = "playbackRate")
    public final void setPlaybackRate(float f) {
        ((SearchPhotosAlbumForLynx) this.mView).setPlaybackRate(f);
    }

    @LynxProp(name = "startplaytime")
    public final void setStartPlayTime(float f) {
        ((SearchPhotosAlbumForLynx) this.mView).setStartPlayTime(f);
    }

    @Override // com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void afterPropsUpdated(StylesDiffMap stylesDiffMap) {
        super.afterPropsUpdated(stylesDiffMap);
        C0YAO.LIZ(this, getLynxContext());
    }

    @Override // X.InterfaceC1222520hoF
    public final View onCreateView(Context context) {
        Intrinsics.checkNotNull(context);
        return new SearchPhotosAlbumForLynx(context);
    }

    @LynxProp(name = "autoplay")
    public final void setAutoPlay(boolean z) {
        SearchPhotosAlbumForLynx searchPhotosAlbumForLynx = (SearchPhotosAlbumForLynx) this.mView;
        if (searchPhotosAlbumForLynx != null) {
            searchPhotosAlbumForLynx.setAutoPlay(z);
        }
    }

    @LynxProp(name = "slideenable")
    public final void setDragEnable(boolean z) {
        SearchPhotosAlbumForLynx searchPhotosAlbumForLynx = (SearchPhotosAlbumForLynx) this.mView;
        if (searchPhotosAlbumForLynx != null) {
            searchPhotosAlbumForLynx.setDragEnable(z);
        }
    }

    @LynxProp(name = "muted")
    public final void setMuted(boolean z) {
        SearchPhotosAlbumForLynx searchPhotosAlbumForLynx = (SearchPhotosAlbumForLynx) this.mView;
        if (searchPhotosAlbumForLynx != null) {
            searchPhotosAlbumForLynx.setMuted(z);
        }
    }

    @LynxProp(name = "objectfit")
    public final void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        SearchPhotosAlbumForLynx searchPhotosAlbumForLynx = (SearchPhotosAlbumForLynx) this.mView;
        if (searchPhotosAlbumForLynx != null) {
            searchPhotosAlbumForLynx.setObjectFit(objectFit);
        }
    }

    @LynxProp(name = "repeat")
    public final void setRepeat(boolean z) {
        SearchPhotosAlbumForLynx searchPhotosAlbumForLynx = (SearchPhotosAlbumForLynx) this.mView;
        if (searchPhotosAlbumForLynx != null) {
            searchPhotosAlbumForLynx.setRepeat(z);
        }
    }

    @LynxProp(name = "stopbydragenable")
    public final void setStopByDragEnable(boolean z) {
        SearchPhotosAlbumForLynx searchPhotosAlbumForLynx = (SearchPhotosAlbumForLynx) this.mView;
        if (searchPhotosAlbumForLynx != null) {
            searchPhotosAlbumForLynx.setStopByDragEnable(z);
        }
    }

    @LynxUIMethod
    public final void seek(ReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        SearchPhotosAlbumForLynx searchPhotosAlbumForLynx = (SearchPhotosAlbumForLynx) this.mView;
        if (searchPhotosAlbumForLynx != null) {
            searchPhotosAlbumForLynx.LJJIIJZLJL(params.getInt("position", 0), params.getBoolean("play", true));
        }
    }

    @LynxProp(name = "disableAutoPlayStart")
    public final void setDisableAutoPlayStart(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disableAutoPlayStart: ");
        sb.append(z);
        C1181120gjT.LIZ("LynxSearchLive", StringBuilderCache.release(sb));
        SearchPhotosAlbumForLynx searchPhotosAlbumForLynx = (SearchPhotosAlbumForLynx) this.mView;
        if (searchPhotosAlbumForLynx != null) {
            searchPhotosAlbumForLynx.setDisableAutoPlayStart(z);
        }
    }

    @LynxProp(name = "logextra")
    public final void setLogExtra(ReadableMap readableMap) {
        SearchPhotosAlbumForLynx searchPhotosAlbumForLynx;
        if (readableMap != null && (searchPhotosAlbumForLynx = (SearchPhotosAlbumForLynx) this.mView) != null) {
            HashMap<String, Object> hashMap = readableMap.toHashMap();
            Intrinsics.checkNotNullExpressionValue(hashMap, "toHashMap(...)");
            searchPhotosAlbumForLynx.setLogExtra(hashMap);
        }
    }

    @Override // X.InterfaceC873960YAd
    @LynxProp(name = "sessionid")
    public void setSessionId(String str) {
        SearchPhotosAlbumForLynx searchPhotosAlbumForLynx;
        if (str != null && str.length() != 0 && (searchPhotosAlbumForLynx = (SearchPhotosAlbumForLynx) this.mView) != null) {
            searchPhotosAlbumForLynx.setSessionId(Integer.parseInt(str));
        }
    }

    @Override // X.InterfaceC1222520hoF
    public final void setupView(View view) {
        SearchPhotosAlbumForLynx view2 = (SearchPhotosAlbumForLynx) view;
        Intrinsics.checkNotNullParameter(view2, "view");
        view2.setEventChangeListener(new ALambdaS951S0100000_14(this, 70));
    }

    @LynxUIMethod
    public final void scrollToIndex(ReadableMap params) {
        SlidesPhotosView slidesPhotosView;
        CommonHorizonView commonHorizonView;
        Intrinsics.checkNotNullParameter(params, "params");
        SearchPhotosAlbumForLynx searchPhotosAlbumForLynx = (SearchPhotosAlbumForLynx) this.mView;
        if (searchPhotosAlbumForLynx != null) {
            int i = params.getInt("index", 0);
            if (CommonHorizonUtils.INSTANCE.isHorizonSearchEnable()) {
                C1660070tBy c1660070tBy = searchPhotosAlbumForLynx.f;
                if (c1660070tBy != null && (commonHorizonView = c1660070tBy.LIZLLL) != null) {
                    commonHorizonView.setCurrentPosition(i, false, 0L);
                    return;
                }
                return;
            }
            SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = searchPhotosAlbumForLynx.e;
            if (searchSlidesPhotosAlbum == null || (slidesPhotosView = searchSlidesPhotosAlbum.LIZLLL) == null) {
                return;
            }
            slidesPhotosView.setCurrentPosition(i, false, 0L, false);
        }
    }

    @LynxProp(name = "awemeindex")
    public void setAwemeIndex(ReadableMap readableMap) {
        SearchPhotosAlbumForLynx searchPhotosAlbumForLynx;
        C873950YAc.LIZ(this);
        if (readableMap != null && (searchPhotosAlbumForLynx = (SearchPhotosAlbumForLynx) this.mView) != null) {
            searchPhotosAlbumForLynx.setAwemeIndex(new C0Y4F((int) readableMap.getDouble("card_rank"), (int) readableMap.getDouble("aweme_index")));
        }
    }

    @LynxProp(name = "btm_info")
    public final void setBtmInfo(ReadableMap readableMap) {
        SearchJson searchJson = SearchJson.LIZ;
        Type type = new TypeToken<SearchBtmInfo>() { // from class: X.0YAS
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        searchJson.getClass();
        SearchBtmInfo searchBtmInfo = (SearchBtmInfo) SearchJson.LIZJ(readableMap, type);
        if (searchBtmInfo != null) {
            ((SearchPhotosAlbumForLynx) this.mView).setBtmInfo(searchBtmInfo);
        }
    }

    @LynxProp(name = "__control")
    public final void setControl(String str) {
        boolean z;
        List listSplit$default;
        SearchPhotosAlbumForLynx searchPhotosAlbumForLynx;
        JSONObject jSONObject;
        SearchPhotosAlbumForLynx searchPhotosAlbumForLynx2;
        if (str != null) {
            boolean z2 = false;
            if (str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_*_"}, false, 0, 6, (Object) null)) != null && listSplit$default.size() == 3) {
                List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_*_"}, false, 0, 6, (Object) null);
                String str2 = (String) listSplit$default2.get(0);
                int iHashCode = str2.hashCode();
                if (iHashCode != 3443508) {
                    if (iHashCode != 3526264) {
                        if (iHashCode == 106440182 && str2.equals("pause") && (searchPhotosAlbumForLynx2 = (SearchPhotosAlbumForLynx) this.mView) != null) {
                            searchPhotosAlbumForLynx2.LJJII();
                            return;
                        }
                        return;
                    }
                    if (!str2.equals("seek")) {
                        return;
                    }
                    try {
                        jSONObject = new JSONObject((String) listSplit$default2.get(1));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.pho37.lyn69", "secon10", "java/lang/Exception", ProfileManager.VERSION);
                        jSONObject = new JSONObject();
                    }
                    SearchPhotosAlbumForLynx searchPhotosAlbumForLynx3 = (SearchPhotosAlbumForLynx) this.mView;
                    if (searchPhotosAlbumForLynx3 == null) {
                        return;
                    }
                    int iOptInt = jSONObject.optInt("position", 0);
                    if (jSONObject.optInt("play") == 1) {
                        z2 = true;
                    }
                    searchPhotosAlbumForLynx3.LJJIIJZLJL(iOptInt, z2);
                    return;
                }
                if (!str2.equals("play") || (searchPhotosAlbumForLynx = (SearchPhotosAlbumForLynx) this.mView) == null) {
                    return;
                }
                searchPhotosAlbumForLynx.LJJIIJ();
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void updateLayout(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        super.updateLayout(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void updateLayoutInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        super.updateLayoutInfo(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
    }
}
