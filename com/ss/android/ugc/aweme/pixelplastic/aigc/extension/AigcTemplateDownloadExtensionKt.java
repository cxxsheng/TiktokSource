package com.ss.android.ugc.aweme.pixelplastic.aigc.extension;

import X.C0GFD;
import X.C0GHA;
import X.C0GJ4;
import X.C0GNG;
import X.C0GYJ;
import X.C2268221DjV;
import X.C425040Gep;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.ugc.aweme.pixelplastic.AigcItem;
import com.ss.ugc.aweme.pixelplastic.AigcSlotParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS9S1210000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public final class AigcTemplateDownloadExtensionKt {
    public static final void LIZIZ(Map<String, Object> map, long j, Ref.IntRef intRef, Function1<? super String, Unit> function1) {
        map.put("download_duration", Long.valueOf(System.currentTimeMillis() - j));
        map.put("success_count", Integer.valueOf(intRef.element));
        function1.invoke("success");
    }

    public static final void LIZ(C0GYJ c0gyj, final List<C0GJ4> aigcResult, C0GHA aigcService, final Map<String, Object> teaMonitor, final C0GNG c0gng, final Function1<? super String, Unit> downloadSuccess, final Function1<? super String, Unit> downloadFail) {
        boolean z;
        final boolean z2;
        String strLIZ;
        String strRelease;
        final C0GYJ input = c0gyj;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(aigcResult, "aigcResult");
        Intrinsics.checkNotNullParameter(aigcService, "aigcService");
        Intrinsics.checkNotNullParameter(teaMonitor, "teaMonitor");
        Intrinsics.checkNotNullParameter(downloadSuccess, "downloadSuccess");
        Intrinsics.checkNotNullParameter(downloadFail, "downloadFail");
        List<AigcSlotParams> listLJFF = input.LJFF();
        String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(input.LIZLLL(), DraftResourceType.TEMPLATE_AIGC);
        Ref.IntRef intRef = new Ref.IntRef();
        final ArrayList arrayList = new ArrayList();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = listLJFF.iterator();
        while (it.hasNext()) {
            List<AigcItem> aigcItems = ((AigcSlotParams) it.next()).getAigcItems();
            if (aigcItems != null) {
                arrayList2.add(aigcItems);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList.addAll((List) it2.next());
        }
        List<AigcItem> listLIZIZ = C425040Gep.LIZIZ(input.LIZJ().LJFF());
        for (final C0GJ4 c0gj4 : aigcResult) {
            if (c0gj4.LJFF().length() == 0) {
                z = true;
            } else {
                z = false;
            }
            Object obj = null;
            if (z && c0gj4.LIZ().length() == 0 && c0gj4.LIZJ().length() > 0) {
                Iterator it3 = arrayList.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    Object next = it3.next();
                    if (Intrinsics.areEqual(((AigcItem) next).getUuid(), c0gj4.LIZLLL())) {
                        obj = next;
                        break;
                    }
                }
                AigcItem aigcItem = (AigcItem) obj;
                if (aigcItem != null) {
                    aigcItem.setPreAigcTextResult(c0gj4.LIZJ());
                    C425040Gep.LIZ(input.LIZJ().LJFF(), aigcItem);
                } else {
                    downloadFail.invoke("slots not match, for aigc i2t");
                }
                int i = intRef.element + 1;
                intRef.element = i;
                if (i >= ((ArrayList) aigcResult).size()) {
                    ToolsLogUtil.i(ToolsLogBusiness.AigcCore.INSTANCE, "aigc template aigcGoPrepareOptimize by net success i2t:)");
                    LIZIZ(teaMonitor, jCurrentTimeMillis, intRef, downloadSuccess);
                }
            } else {
                if (c0gj4.LJFF().length() > 0) {
                    z2 = true;
                    strLIZ = c0gj4.LJFF();
                } else {
                    z2 = false;
                    strLIZ = c0gj4.LIZ();
                }
                if (z2) {
                    if (c0gj4.LJ().length() > 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(c0gj4.LIZLLL());
                        sb.append('.');
                        sb.append(c0gj4.LJ());
                        strRelease = StringBuilderCache.release(sb);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(c0gj4.LIZLLL());
                        sb2.append(".mp4");
                        strRelease = StringBuilderCache.release(sb2);
                    }
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(c0gj4.LIZLLL());
                    sb3.append(".png");
                    strRelease = StringBuilderCache.release(sb3);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strLIZIZ);
                sb4.append(strRelease);
                final String strRelease2 = StringBuilderCache.release(sb4);
                if (listLIZIZ != null) {
                    Iterator<T> it4 = listLIZIZ.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        Object next2 = it4.next();
                        AigcItem aigcItem2 = (AigcItem) next2;
                        if (aigcItem2 != null && Intrinsics.areEqual(aigcItem2.getUuid(), c0gj4.LIZLLL()) && Intrinsics.areEqual(aigcItem2.getPreAigcResult(), strRelease2)) {
                            if (next2 != null) {
                                ToolsLogUtil.i(ToolsLogBusiness.AigcCore.INSTANCE, "aigc template file download skip");
                                Iterator it5 = arrayList.iterator();
                                while (true) {
                                    if (!it5.hasNext()) {
                                        break;
                                    }
                                    Object next3 = it5.next();
                                    if (Intrinsics.areEqual(((AigcItem) next3).getUuid(), c0gj4.LIZLLL())) {
                                        obj = next3;
                                        break;
                                    }
                                }
                                AigcItem aigcItem3 = (AigcItem) obj;
                                if (aigcItem3 != null) {
                                    aigcItem3.setPreAigcResult(strRelease2);
                                }
                                int i2 = intRef.element + 1;
                                intRef.element = i2;
                                if (i2 >= ((ArrayList) aigcResult).size()) {
                                    ToolsLogUtil.i(ToolsLogBusiness.AigcCore.INSTANCE, "aigc template aigcGoPrepareOptimize by net success i2i/i2v :) from cache");
                                    LIZIZ(teaMonitor, jCurrentTimeMillis, intRef, downloadSuccess);
                                }
                            }
                        }
                    }
                }
                C0GFD c0gfdLIZJ = input.LIZJ();
                input = input;
                final Ref.IntRef intRef2 = intRef;
                String str = strRelease;
                aigcService.LJIIIZ(c0gfdLIZJ, strLIZ, str, strLIZIZ, CollectionsKt__CollectionsKt.emptyList(), 3, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.pixelplastic.aigc.extension.AigcTemplateDownloadExtensionKt$aigcDownload$3$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        Object next4;
                        if (z2) {
                            C0GNG c0gng2 = c0gng;
                            if (c0gng2 != null) {
                                c0gng2.LJI(1);
                            }
                        } else {
                            C0GNG c0gng3 = c0gng;
                            if (c0gng3 != null) {
                                c0gng3.LIZ(1);
                            }
                        }
                        C0GNG c0gng4 = c0gng;
                        if (c0gng4 != null) {
                            c0gng4.LIZLLL(strRelease2);
                        }
                        List<AigcItem> list = arrayList;
                        C0GJ4 c0gj42 = c0gj4;
                        Iterator<T> it6 = list.iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                next4 = it6.next();
                                if (Intrinsics.areEqual(((AigcItem) next4).getUuid(), c0gj42.LIZLLL())) {
                                    break;
                                }
                            } else {
                                next4 = null;
                                break;
                            }
                        }
                        AigcItem aigcItem4 = (AigcItem) next4;
                        if (aigcItem4 != null) {
                            String str2 = strRelease2;
                            C0GYJ c0gyj2 = input;
                            aigcItem4.setPreAigcResult(str2);
                            C425040Gep.LIZ(c0gyj2.LIZJ().LJFF(), aigcItem4);
                        } else {
                            downloadFail.invoke("slots not match");
                        }
                        Ref.IntRef intRef3 = intRef2;
                        int i3 = intRef3.element + 1;
                        intRef3.element = i3;
                        if (i3 >= aigcResult.size()) {
                            ToolsLogUtil.i(ToolsLogBusiness.AigcCore.INSTANCE, "aigc template aigcGoPrepareOptimize by net success i2i/i2v :)");
                            AigcTemplateDownloadExtensionKt.LIZIZ(teaMonitor, jCurrentTimeMillis, intRef2, downloadSuccess);
                        }
                        return Unit.INSTANCE;
                    }
                }, new ALambdaS9S1210000_9(z2, (boolean) c0gng, (C0GNG) downloadFail, (Function1<? super String, Unit>) strLIZ, (String) 0));
                intRef = intRef;
            }
        }
    }
}
