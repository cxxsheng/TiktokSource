package com.ss.android.ugc.aweme.tools.draft.repository.handlers.save;

import X.C0TW1;
import X.C0TWK;
import X.C2268221DjV;
import X.C2315281FdD;
import X.C410370FwG;
import X.C426320Ggt;
import X.C715310Ruw;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.DraftFileUtils;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.draft.repository.SimpleDraftSaveHandler;
import com.ss.android.ugc.aweme.familiar.LayoutVersion;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasFilterParam;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.familiar.canvas.Component;
import com.ss.android.ugc.aweme.familiar.canvas.Cover;
import com.ss.android.ugc.aweme.familiar.canvas.CustomLayout;
import com.ss.android.ugc.aweme.familiar.canvas.Image;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayoutExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.ImageView;
import com.ss.android.ugc.aweme.services.share_story.layout.ViewContainer;
import com.ss.android.ugc.aweme.services.share_story.util.SerializerUtilKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS193S1100000_17;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;

/* loaded from: classes11.dex */
public final class CustomLayoutSaveHandler extends SimpleDraftSaveHandler {
    @Override // com.ss.android.ugc.aweme.draft.repository.SimpleDraftSaveHandler
    public final List<C0TW1> LJI(C426320Ggt<VideoPublishEditModel> params) {
        LayoutVersion layoutVersion;
        String customLayout;
        ArrayList arrayList;
        ArrayList arrayList2;
        List<Image> image;
        Component component;
        List<Image> image2;
        Component component2;
        Component component3;
        Cover cover;
        String path;
        Intrinsics.checkNotNullParameter(params, "params");
        AwemeDraft awemeDraft = params.LIZIZ;
        Intrinsics.checkNotNull(awemeDraft);
        CanvasExtra extra = awemeDraft.LJIJJ().getExtra();
        ArrayList arrayList3 = null;
        if (extra != null) {
            layoutVersion = extra.getLayoutVersion();
        } else {
            layoutVersion = null;
        }
        if (layoutVersion == LayoutVersion.DYNAMIC_LAYOUT) {
            try {
                LJII(awemeDraft);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.rep.han1.sav8.cus22", "gdrsacom5", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return new ArrayList();
        }
        ArrayList arrayList4 = new ArrayList();
        CanvasExtra extra2 = awemeDraft.LJIJJ().getExtra();
        if (extra2 != null) {
            customLayout = extra2.getCustomLayout();
        } else {
            customLayout = null;
        }
        if (TextUtils.isEmpty(customLayout)) {
            return arrayList4;
        }
        Intrinsics.checkNotNull(customLayout);
        try {
            arrayList = new ArrayList();
            JSONArray jSONArray = new JSONArray(customLayout);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                CustomLayout customLayout2 = (CustomLayout) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONArray.optJSONObject(i)), CustomLayout.class);
                if (customLayout2 != null && (component3 = customLayout2.getComponent()) != null && (cover = component3.getCover()) != null && (path = cover.getPath()) != null) {
                    arrayList.add(path);
                }
                if (customLayout2 == null || (component2 = customLayout2.getComponent()) == null) {
                    image = null;
                } else {
                    image = component2.getImage();
                }
                if (!C410370FwG.LIZ(image) && customLayout2 != null && (component = customLayout2.getComponent()) != null && (image2 = component.getImage()) != null) {
                    Iterator<T> it = image2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Image) it.next()).getUrl());
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.rep.han1.sav8.cus22", "golpatli", "java/lang/Exception", ProfileManager.VERSION);
            arrayList = new ArrayList();
        }
        if (!arrayList.isEmpty()) {
            arrayList2 = arrayList;
        } else {
            arrayList2 = null;
        }
        if (arrayList2 != null) {
            arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                String strLJI = C2315281FdD.LJI((String) it2.next());
                if (strLJI == null) {
                    strLJI = "";
                }
                arrayList3.add(strLJI);
            }
        }
        arrayList4.add(C0TWK.LIZLLL(arrayList, arrayList3, DraftResourceType.CUSTOM_LAYOUT, false, new ALambdaS482S0200000_9((List) arrayList, (List<String>) awemeDraft, (AwemeDraft) 159)));
        return arrayList4;
    }

    public static void LJII(AwemeDraft awemeDraft) {
        String customLayout;
        ViewContainer container;
        List<CanvasFilterParam> transformInfo;
        CanvasExtra extra;
        String customLayout2;
        String strReplace$default;
        CanvasExtra extra2;
        String strLIZIZ = awemeDraft.LIZIZ();
        CanvasExtra extra3 = awemeDraft.LJIJJ().getExtra();
        if (extra3 != null && (customLayout = extra3.getCustomLayout()) != null) {
            String absolutePath = C2268221DjV.LIZ().LJLL().LJ(strLIZIZ).LIZ.getAbsolutePath();
            int i = 0;
            DynamicLayout dynamicLayout = SerializerUtilKt.toDynamicLayout(new JSONArray(customLayout).get(0).toString());
            if (dynamicLayout != null && (container = dynamicLayout.getContainer()) != null) {
                List listFindAllView = DynamicLayoutExtKt.findAllView(container, ImageView.class);
                String customLayout3 = null;
                if (listFindAllView != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listFindAllView) {
                        ImageView imageView = (ImageView) obj;
                        if ((!StringsKt__StringsKt.isBlank(imageView.getUrl())) && new File(imageView.getUrl()).isFile()) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ImageView imageView2 = (ImageView) it.next();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(imageView2.getUrl());
                        sb.append("       ");
                        sb.append(absolutePath);
                        sb.append('/');
                        String strLJI = C2315281FdD.LJI(imageView2.getUrl());
                        if (strLJI == null) {
                            strLJI = "";
                        }
                        sb.append(strLJI);
                        StringBuilderCache.release(sb);
                        String url = imageView2.getUrl();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(absolutePath);
                        sb2.append("/share_story/");
                        String strLJI2 = C2315281FdD.LJI(imageView2.getUrl());
                        if (strLJI2 == null) {
                            strLJI2 = "";
                        }
                        sb2.append(strLJI2);
                        arrayList2.add(TuplesKt.to(url, StringBuilderCache.release(sb2)));
                    }
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        Pair pair = (Pair) it2.next();
                        if (!Intrinsics.areEqual(pair.getFirst(), pair.getSecond())) {
                            String strLIZJ = DraftFileUtils.LIZJ((String) pair.getFirst(), (String) pair.getSecond());
                            if (Intrinsics.areEqual(strLIZJ, "success") && strLIZJ != null && (extra = awemeDraft.LJIJJ().getExtra()) != null && (customLayout2 = extra.getCustomLayout()) != null && (strReplace$default = StringsKt__StringsJVMKt.replace$default(customLayout2, (String) pair.getFirst(), (String) pair.getSecond(), false, 4, (Object) null)) != null && (extra2 = awemeDraft.LJIJJ().getExtra()) != null) {
                                extra2.setCustomLayout(strReplace$default);
                            }
                        }
                    }
                    CanvasExtra extra4 = awemeDraft.LJIJJ().getExtra();
                    if (extra4 != null) {
                        customLayout3 = extra4.getCustomLayout();
                    }
                    String string = new JSONArray(customLayout3).get(0).toString();
                    CanvasVideoData canvasVideoDataLJIJJ = awemeDraft.LJIJJ();
                    if (canvasVideoDataLJIJJ != null && (transformInfo = canvasVideoDataLJIJJ.getTransformInfo()) != null) {
                        int i2 = 0;
                        for (Object obj2 : transformInfo) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            ((CanvasFilterParam) obj2).setAnimJsonParam(string);
                            i2 = i3;
                        }
                    }
                    List<CanvasSegment> sourceInfo = awemeDraft.LJIJJ().getSourceInfo();
                    if (sourceInfo != null) {
                        for (Object obj3 : sourceInfo) {
                            int i4 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            CanvasSegment canvasSegment = (CanvasSegment) obj3;
                            if (!NetworkUtils.LIZJ(canvasSegment.getSourcePath())) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(absolutePath);
                                sb3.append("/share_story/");
                                String strLJI3 = C2315281FdD.LJI(canvasSegment.getSourcePath());
                                if (strLJI3 == null) {
                                    strLJI3 = "";
                                }
                                sb3.append(strLJI3);
                                String strRelease = StringBuilderCache.release(sb3);
                                if (!Intrinsics.areEqual(canvasSegment.getSourcePath(), strRelease) && new File(canvasSegment.getSourcePath()).isFile()) {
                                    String strLIZJ2 = DraftFileUtils.LIZJ(canvasSegment.getSourcePath(), strRelease);
                                    if (Intrinsics.areEqual(strLIZJ2, "success") && strLIZJ2 != null) {
                                        canvasSegment.setSourcePath(strRelease);
                                    }
                                }
                            }
                            i = i4;
                        }
                    }
                    Intrinsics.checkNotNullExpressionValue(awemeDraft.LJLILLLLZI(), "getNleData(...)");
                    if (!StringsKt__StringsKt.isBlank(r1)) {
                        C715310Ruw.LJ("", new ALambdaS193S1100000_17(awemeDraft, string, 1));
                    }
                }
            }
        }
    }
}
