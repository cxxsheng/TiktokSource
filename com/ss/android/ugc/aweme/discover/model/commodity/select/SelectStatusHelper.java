package com.ss.android.ugc.aweme.discover.model.commodity.select;

import X.C1192580h1x;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SelectStatusHelper {
    public static final Companion Companion = new Companion();
    public Map<String, BusinessItem> businessInfo;
    public final List<SelectItemStatus> forceAppendStatus;
    public Map<String, String> itemNeedDelete;
    public Pair<? extends SelectItemStatus, Boolean> mLatestChangedStatus;
    public Map<String, SelectItemStatus> mutexMap = new LinkedHashMap();
    public List<RenderLine> renderInfo;
    public SelectListStatus statusTree;
    public UpdateSelect updateSelect;

    public static final class Companion {
    }

    public final Map<String, BusinessItem> LIZJ() {
        return this.businessInfo;
    }

    public final List<RenderLine> LJI() {
        return this.renderInfo;
    }

    public final SelectListStatus LJIIIZ() {
        return this.statusTree;
    }

    public final UpdateSelect LJIIJ() {
        return this.updateSelect;
    }

    public final Map<String, String> LJFF() {
        UpdateSelect updateSelect = this.updateSelect;
        if (updateSelect != null) {
            return updateSelect.getRebackParams();
        }
        return null;
    }

    public SelectStatusHelper() {
        SelectListStatus selectListStatus = new SelectListStatus();
        selectListStatus.setDataId("root_data_id");
        this.statusTree = selectListStatus;
        this.forceAppendStatus = new ArrayList();
        this.itemNeedDelete = new LinkedHashMap();
    }

    public final String getSessionFilterInfoJsonFromStatusTree() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        SelectItemStatus selectItemStatus = null;
        for (SelectItemStatus selectItemStatus2 : this.statusTree.getSubSelectItemList()) {
            if (Intrinsics.areEqual(selectItemStatus2.getType(), "by_city")) {
                selectItemStatus = selectItemStatus2;
            }
        }
        if (selectItemStatus != null) {
            jSONObject.put("city_select_status", C1192580h1x.LIZIZ.anyToJsonObject(selectItemStatus, GsonUtil.getGson()));
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final List<String> LJII() {
        ArrayList arrayList = new ArrayList();
        for (SelectItemStatus selectItemStatus : this.statusTree.getSubSelectItemList()) {
            if (Intrinsics.areEqual(selectItemStatus.getType(), "sort")) {
                String dataId = selectItemStatus.getDataId();
                if (dataId != null) {
                    arrayList.add(dataId);
                }
            } else if (Intrinsics.areEqual(selectItemStatus.getType(), "filter")) {
                if (selectItemStatus instanceof SelectListStatus) {
                    Iterator<T> it = ((SelectListStatus) selectItemStatus).getSubSelectItemList().iterator();
                    while (it.hasNext()) {
                        String dataId2 = ((SelectItemStatus) it.next()).getDataId();
                        if (dataId2 != null) {
                            arrayList.add(dataId2);
                        }
                    }
                } else {
                    String dataId3 = selectItemStatus.getDataId();
                    if (dataId3 != null) {
                        arrayList.add(dataId3);
                    }
                }
            } else if (Intrinsics.areEqual(selectItemStatus.getType(), "by_scope") || Intrinsics.areEqual(selectItemStatus.getType(), "by_category") || Intrinsics.areEqual(selectItemStatus.getType(), "by_rank")) {
                if (selectItemStatus instanceof SelectListStatus) {
                    Iterator<T> it2 = ((SelectListStatus) selectItemStatus).getSubSelectItemList().iterator();
                    while (it2.hasNext()) {
                        String dataId4 = ((SelectItemStatus) it2.next()).getDataId();
                        if (dataId4 != null) {
                            arrayList.add(dataId4);
                        }
                    }
                } else {
                    String dataId5 = selectItemStatus.getDataId();
                    if (dataId5 != null) {
                        arrayList.add(dataId5);
                    }
                }
            }
        }
        return arrayList;
    }

    public final List<JSONObject> getFilterTotalListForMob() throws JSONException {
        String optionType;
        String dataId;
        String text;
        String optionType2;
        String dataId2;
        ArrayList arrayList = new ArrayList();
        for (SelectItemStatus selectItemStatus : this.statusTree.getSubSelectItemList()) {
            String text2 = null;
            if (selectItemStatus instanceof SelectListStatus) {
                JSONObject jSONObject = new JSONObject();
                if (selectItemStatus != null) {
                    optionType = selectItemStatus.getOptionType();
                } else {
                    optionType = null;
                }
                jSONObject.put("option_type", optionType);
                if (selectItemStatus != null) {
                    dataId = selectItemStatus.getDataId();
                } else {
                    dataId = null;
                }
                jSONObject.put("option_id", dataId);
                if (selectItemStatus != null) {
                    text = selectItemStatus.getText();
                } else {
                    text = null;
                }
                jSONObject.put("option", text);
                jSONObject.put("option_wordlist", getWordListForMob(null, ((SelectListStatus) selectItemStatus).getSubSelectItemList()));
                arrayList.add(jSONObject);
            } else if (selectItemStatus instanceof SelectItemStatus) {
                JSONObject jSONObject2 = new JSONObject();
                if (selectItemStatus != null) {
                    optionType2 = selectItemStatus.getOptionType();
                } else {
                    optionType2 = null;
                }
                jSONObject2.put("option_type", optionType2);
                if (selectItemStatus != null) {
                    dataId2 = selectItemStatus.getDataId();
                } else {
                    dataId2 = null;
                }
                jSONObject2.put("option_id", dataId2);
                if (selectItemStatus != null) {
                    text2 = selectItemStatus.getText();
                }
                jSONObject2.put("option", text2);
                arrayList.add(jSONObject2);
            }
        }
        return arrayList;
    }

    public final void LJIIZILJ(List<RenderLine> list) {
        this.renderInfo = list;
    }

    public final void LJIJJ(UpdateSelect updateSelect) {
        this.updateSelect = updateSelect;
    }

    public static String LIZIZ(Float f) throws NumberFormatException {
        if (f == null) {
            return "";
        }
        try {
            String string = f.toString();
            float f2 = Float.parseFloat(string);
            boolean z = true;
            if (f2 % 1 != 0.0f) {
                z = false;
            }
            if (z) {
                return String.valueOf((int) f2);
            }
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mo.com5.sel2.sel6", "forte", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static SelectItemStatus LJ(SelectItemStatus selectStatus) {
        SelectListStatus selectListStatus;
        List<SelectItemStatus> subSelectItemList;
        Intrinsics.checkNotNullParameter(selectStatus, "selectStatus");
        if ((selectStatus instanceof SelectListStatus) && (subSelectItemList = (selectListStatus = (SelectListStatus) selectStatus).getSubSelectItemList()) != null && !subSelectItemList.isEmpty()) {
            return LJ(selectListStatus.getSubSelectItemList().get(0));
        }
        return selectStatus;
    }

    public final void LJIIL(SelectInfo data) {
        Intrinsics.checkNotNullParameter(data, "data");
        SelectItemStatus selectItemStatusCreateSelectItemStatus = createSelectItemStatus("root_data_id", true);
        Intrinsics.checkNotNull(selectItemStatusCreateSelectItemStatus, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.model.commodity.select.SelectListStatus");
        this.statusTree = (SelectListStatus) selectItemStatusCreateSelectItemStatus;
        this.mutexMap.clear();
        this.itemNeedDelete.clear();
        this.mLatestChangedStatus = null;
        this.renderInfo = data.getRenderInfo();
        this.businessInfo = data.getBusinessInfo();
        data.injectData(this);
        this.forceAppendStatus.clear();
    }

    public final void LJIILL(SelectItemStatus selectItemStatus) {
        Intrinsics.checkNotNullParameter(selectItemStatus, "selectItemStatus");
        LJIJ(selectItemStatus);
        SelectListStatus parentSelectList = selectItemStatus.getParentSelectList();
        if (parentSelectList == null) {
            return;
        }
        parentSelectList.getSubSelectItemList().remove(selectItemStatus);
        if (parentSelectList.getSubSelectItemList().isEmpty() && !Intrinsics.areEqual(parentSelectList.getDataId(), "root_data_id")) {
            LJIILL(parentSelectList);
        } else {
            this.mLatestChangedStatus = new Pair<>(selectItemStatus, Boolean.FALSE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
    
        r4.forceAppendStatus.add(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void addForceAppendStatus(com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus r5) {
        /*
            r4 = this;
            java.lang.String r0 = "status"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.List<com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus> r0 = r4.forceAppendStatus
            java.util.Iterator r3 = r0.iterator()
        Lb:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L28
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus r0 = (com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus) r0
            java.lang.String r1 = r0.getDataId()
            java.lang.String r0 = r5.getDataId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lb
            if (r2 != 0) goto L2d
        L28:
            java.util.List<com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus> r0 = r4.forceAppendStatus
            r0.add(r5)
        L2d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper.addForceAppendStatus(com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus):void");
    }

    public final void removeForceAppendStatus(String dataId) {
        Intrinsics.checkNotNullParameter(dataId, "dataId");
        for (Object obj : this.forceAppendStatus) {
            if (Intrinsics.areEqual(((SelectItemStatus) obj).getDataId(), dataId)) {
                if (obj != null) {
                    this.forceAppendStatus.remove(obj);
                    return;
                }
                return;
            }
        }
    }

    public final SelectItemStatus LJIIIIZZ(String str) {
        boolean z;
        SelectListStatus selectListStatus;
        Object next;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"#"}, false, 0, 6, (Object) null);
        if (listSplit$default.isEmpty()) {
            return null;
        }
        List<SelectItemStatus> subSelectItemList = this.statusTree.getSubSelectItemList();
        SelectItemStatus selectItemStatus = null;
        for (Object obj : listSplit$default) {
            if (subSelectItemList != null) {
                Iterator<T> it = subSelectItemList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((SelectItemStatus) next).getDataId(), obj)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                selectItemStatus = (SelectItemStatus) next;
            } else {
                selectItemStatus = null;
            }
            if ((selectItemStatus instanceof SelectListStatus) && (selectListStatus = (SelectListStatus) selectItemStatus) != null) {
                subSelectItemList = selectListStatus.getSubSelectItemList();
            } else {
                subSelectItemList = null;
            }
        }
        return selectItemStatus;
    }

    public final List<JSONObject> LJIIJJI(String str) throws JSONException {
        Object next;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.statusTree.getSubSelectItemList().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((SelectItemStatus) next).getDataId(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        SelectItemStatus selectItemStatus = (SelectItemStatus) next;
        if (selectItemStatus != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("option_type", selectItemStatus.getOptionType());
            jSONObject.put("option_id", selectItemStatus.getDataId());
            jSONObject.put("option", selectItemStatus.getLogText());
            arrayList.add(jSONObject);
        }
        return arrayList;
    }

    public final void LJIJ(SelectItemStatus selectItemStatus) {
        String statusPath;
        if (selectItemStatus instanceof SelectListStatus) {
            Iterator<T> it = ((SelectListStatus) selectItemStatus).getSubSelectItemList().iterator();
            while (it.hasNext()) {
                LJIJ((SelectItemStatus) it.next());
            }
        }
        String textType = selectItemStatus.getTextType();
        if (textType == null) {
            textType = "";
        }
        String dataId = selectItemStatus.getDataId();
        if (dataId != null) {
            if (Intrinsics.areEqual(textType, "VAL")) {
                statusPath = selectItemStatus.getStatusPath();
            } else {
                statusPath = null;
            }
            this.itemNeedDelete.put(dataId, statusPath);
        }
        Map<String, SelectItemStatus> map = this.mutexMap;
        TypeIntrinsics.asMutableMap(map).remove(selectItemStatus.getMutex());
    }

    public final void LJIJJLI(SelectItemStatus selectItemStatus) {
        BusinessItem businessItem;
        Set<RenderItem> renderItemList;
        Intrinsics.checkNotNullParameter(selectItemStatus, "selectItemStatus");
        Map<String, BusinessItem> map = this.businessInfo;
        if (map != null && (businessItem = map.get(selectItemStatus.getDataId())) != null && (renderItemList = businessItem.getRenderItemList()) != null) {
            for (RenderItem renderItem : renderItemList) {
                if (Intrinsics.areEqual(renderItem.getTextType(), "VAL")) {
                    if (Intrinsics.areEqual(selectItemStatus.getStatusPath(), renderItem.getStatusPath())) {
                        renderItem.updateStatusOfRenderTree(selectItemStatus);
                    }
                } else {
                    renderItem.updateStatusOfRenderTree(selectItemStatus);
                }
            }
        }
        if (selectItemStatus instanceof SelectListStatus) {
            Iterator<T> it = ((SelectListStatus) selectItemStatus).getSubSelectItemList().iterator();
            while (it.hasNext()) {
                LJIJJLI((SelectItemStatus) it.next());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x023e A[PHI: r11
      0x023e: PHI (r11v1 java.lang.Float) = (r11v0 java.lang.Float), (r11v3 java.lang.Float) binds: [B:122:0x023a, B:74:0x014e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus LIZ(com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem r13) {
        /*
            Method dump skipped, instructions count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper.LIZ(com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem):com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<org.json.JSONObject> getWordListForMob(java.lang.String r8, java.util.List<com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus> r9) {
        /*
            r7 = this;
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            if (r8 == 0) goto Ld
            int r0 = r8.length()
            if (r0 != 0) goto L12
        Ld:
            if (r9 != 0) goto L10
            return r4
        L10:
            if (r8 == 0) goto La8
        L12:
            int r0 = r8.length()
            if (r0 == 0) goto La8
            r0 = 0
        L19:
            r6 = 0
            if (r0 != 0) goto La1
            com.ss.android.ugc.aweme.discover.model.commodity.select.SelectListStatus r0 = r7.statusTree
            java.util.List r0 = r0.getSubSelectItemList()
            java.util.Iterator r3 = r0.iterator()
        L26:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L9f
            java.lang.Object r2 = r3.next()
            r1 = r2
            com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus r1 = (com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus) r1
            java.lang.String r0 = r1.getDataId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
            if (r0 == 0) goto L26
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.discover.model.commodity.select.SelectListStatus
            if (r0 == 0) goto L26
        L41:
            com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus r2 = (com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus) r2
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.discover.model.commodity.select.SelectListStatus
            if (r0 == 0) goto L51
            com.ss.android.ugc.aweme.discover.model.commodity.select.SelectListStatus r2 = (com.ss.android.ugc.aweme.discover.model.commodity.select.SelectListStatus) r2
            if (r2 == 0) goto L51
            java.util.List r9 = r2.getSubSelectItemList()
            if (r9 != 0) goto L55
        L51:
            java.util.List r9 = kotlin.collections.CollectionsKt.emptyList()
        L55:
            java.util.Iterator r5 = r9.iterator()
        L59:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lab
            java.lang.Object r3 = r5.next()
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus
            if (r0 == 0) goto L59
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            r0 = r3
            com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus r0 = (com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus) r0
            if (r0 == 0) goto L9d
            java.lang.String r1 = r0.getOptionType()
        L75:
            java.lang.String r0 = "option_type"
            r2.put(r0, r1)
            r0 = r3
            com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus r0 = (com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus) r0
            if (r0 == 0) goto L9b
            java.lang.String r1 = r0.getDataId()
        L83:
            java.lang.String r0 = "option_id"
            r2.put(r0, r1)
            com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus r3 = (com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus) r3
            if (r3 == 0) goto L99
            java.lang.String r1 = r3.getLogText()
        L90:
            java.lang.String r0 = "option"
            r2.put(r0, r1)
            r4.add(r2)
            goto L59
        L99:
            r1 = r6
            goto L90
        L9b:
            r1 = r6
            goto L83
        L9d:
            r1 = r6
            goto L75
        L9f:
            r2 = r6
            goto L41
        La1:
            if (r9 != 0) goto L55
            java.util.List r9 = kotlin.collections.CollectionsKt.emptyList()
            goto L55
        La8:
            r0 = 1
            goto L19
        Lab:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper.getWordListForMob(java.lang.String, java.util.List):java.util.List");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String LIZLLL(String str, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(this.statusTree.getSubSelectItemList());
        arrayList3.addAll(this.forceAppendStatus);
        Iterator it = arrayList3.iterator();
        SelectItemStatus selectItemStatusLJ = null;
        SelectItemStatus selectItemStatus = null;
        SelectItemStatus selectItemStatus2 = null;
        SelectItemStatus selectItemStatus3 = null;
        while (it.hasNext()) {
            SelectItemStatus selectItemStatus4 = (SelectItemStatus) it.next();
            String type = selectItemStatus4.getType();
            if (type != null) {
                switch (type.hashCode()) {
                    case -1299851445:
                        if (!type.equals("by_hotel_filter")) {
                            break;
                        } else {
                            arrayList2.add(selectItemStatus4);
                            break;
                        }
                    case -1274492040:
                        if (!type.equals("filter")) {
                            break;
                        } else {
                            arrayList2.add(selectItemStatus4);
                            break;
                        }
                    case -526579700:
                        if (!type.equals("by_address")) {
                            break;
                        } else {
                            selectItemStatus = selectItemStatus4;
                            break;
                        }
                    case 114581:
                        if (!type.equals("tab")) {
                            break;
                        } else {
                            arrayList2.add(selectItemStatus4);
                            break;
                        }
                    case 3536286:
                        if (!type.equals("sort")) {
                            break;
                        } else {
                            arrayList.add(selectItemStatus4);
                            selectItemStatusLJ = selectItemStatus4;
                            break;
                        }
                    case 59224433:
                        if (!type.equals("has_goods")) {
                            break;
                        } else {
                            arrayList2.add(LJ(selectItemStatus4));
                            break;
                        }
                    case 335963219:
                        if (!type.equals("by_city")) {
                            break;
                        } else {
                            selectItemStatus3 = selectItemStatus4;
                            break;
                        }
                    case 336402196:
                        if (!type.equals("by_rank")) {
                            break;
                        } else {
                            selectItemStatusLJ = LJ(selectItemStatus4);
                            if (selectItemStatusLJ == null) {
                                break;
                            } else {
                                arrayList.add(selectItemStatusLJ);
                                break;
                            }
                        }
                    case 1839517804:
                        if (!type.equals("by_scope")) {
                            break;
                        } else {
                            arrayList2.add(LJ(selectItemStatus4));
                            break;
                        }
                    case 1839895135:
                        if (!type.equals("by_speed")) {
                            break;
                        } else {
                            arrayList2.add(LJ(selectItemStatus4));
                            break;
                        }
                    case 1896288806:
                        if (!type.equals("by_calendar")) {
                            break;
                        } else {
                            selectItemStatus2 = selectItemStatus4;
                            break;
                        }
                    case 2118846457:
                        if (!type.equals("has_delivery")) {
                            break;
                        } else {
                            arrayList2.add(LJ(selectItemStatus4));
                            break;
                        }
                    case 2125124582:
                        if (!type.equals("by_category")) {
                            break;
                        } else {
                            arrayList2.add(LJ(selectItemStatus4));
                            break;
                        }
                }
            }
            arrayList2.add(LJ(selectItemStatus4));
        }
        if (selectItemStatusLJ != null) {
            jSONObject.put("sorts_select_status", C1192580h1x.LIZIZ.anyToJsonObject(selectItemStatusLJ, GsonUtil.getGson()));
        }
        if (!arrayList.isEmpty()) {
            jSONObject.put("poi_sorts_select_status", C1192580h1x.LIZIZ.jsonArray(GsonUtil.toJson(arrayList)));
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            String endTime = ((SelectItemStatus) it2.next()).getEndTime();
            if (endTime != null && (!StringsKt__StringsKt.isBlank(endTime))) {
                try {
                    if (Long.parseLong(endTime) - NetworkUtils.getServerTime() <= 120) {
                        it2.remove();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mo.com5.sel2.sel6", "gjfstatre", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        C1192580h1x c1192580h1x = C1192580h1x.LIZIZ;
        jSONObject.put("filters_select_status", c1192580h1x.jsonArray(GsonUtil.toJson(arrayList2)));
        if (selectItemStatus != null) {
            jSONObject.put("delivery_address", c1192580h1x.anyToJsonObject(selectItemStatus, GsonUtil.getGson()));
        }
        if (selectItemStatus2 != null) {
            jSONObject.put("calendar_select", c1192580h1x.anyToJsonObject(selectItemStatus2, GsonUtil.getGson()));
        }
        if (selectItemStatus3 != null) {
            jSONObject.put("city_select_status", c1192580h1x.anyToJsonObject(selectItemStatus3, GsonUtil.getGson()));
        }
        jSONObject.put("is_hidden", z);
        jSONObject.put("is_from_select_board", !z);
        if (!TextUtils.isEmpty(str)) {
            jSONObject.put("data_id", str);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01c2 A[PHI: r9
      0x01c2: PHI (r9v1 java.lang.Float) = (r9v0 java.lang.Float), (r9v3 java.lang.Float) binds: [B:107:0x01be, B:76:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus createSelectItemStatus(java.lang.String r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper.createSelectItemStatus(java.lang.String, boolean):com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus");
    }

    public final void LJIILIIL(SelectInfo data, RenderItem targetComponent, String targetDataId) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(targetComponent, "targetComponent");
        Intrinsics.checkNotNullParameter(targetDataId, "targetDataId");
        this.renderInfo = data.getRenderInfo();
        LJIL(targetDataId, null, false);
        data.replaceFilterComponent(targetComponent, this);
    }

    public final void LJIILJJIL(List<String> dataIdList, SelectListStatus parentSelectList, SelectItemStatus selectItemStatus) {
        SelectItemStatus selectItemStatusCreateSelectItemStatus;
        Intrinsics.checkNotNullParameter(dataIdList, "dataIdList");
        Intrinsics.checkNotNullParameter(parentSelectList, "parentSelectList");
        Intrinsics.checkNotNullParameter(selectItemStatus, "selectItemStatus");
        if (dataIdList.isEmpty()) {
            return;
        }
        String str = (String) CollectionsKt__MutableCollectionsKt.removeFirst(dataIdList);
        if (dataIdList.isEmpty()) {
            selectItemStatusCreateSelectItemStatus = selectItemStatus;
        } else {
            selectItemStatusCreateSelectItemStatus = createSelectItemStatus(str, !dataIdList.isEmpty());
        }
        selectItemStatusCreateSelectItemStatus.setParentSelectList(parentSelectList);
        parentSelectList.getSubSelectItemList().add(selectItemStatusCreateSelectItemStatus);
        String mutex = selectItemStatusCreateSelectItemStatus.getMutex();
        if (mutex != null) {
            SelectItemStatus selectItemStatus2 = this.mutexMap.get(mutex);
            if (selectItemStatus2 != null) {
                LJIILL(selectItemStatus2);
            }
            this.mutexMap.put(mutex, selectItemStatusCreateSelectItemStatus);
        }
        if (selectItemStatusCreateSelectItemStatus instanceof SelectListStatus) {
            LJIILJJIL(dataIdList, (SelectListStatus) selectItemStatusCreateSelectItemStatus, selectItemStatus);
        }
    }

    public final void LJIJI(SelectInfo data, Set<RenderLine> set, List<String> list) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.renderInfo = data.getRenderInfo();
        this.businessInfo = data.getBusinessInfo();
        data.updateChangedRenderLines(set, this);
        Iterator<RenderLine> it = set.iterator();
        while (it.hasNext()) {
            List<RenderItem> renderItemList = it.next().getRenderItemList();
            if (renderItemList != null) {
                for (RenderItem renderItem : renderItemList) {
                    if (Intrinsics.areEqual(renderItem.getStyleId(), "quick_filter_style")) {
                        Map<String, SelectItemStatus> map = this.mutexMap;
                        TypeIntrinsics.asMutableMap(map).remove(renderItem.getNeedMutex());
                    }
                }
            }
        }
        if (list != null) {
            Iterator<SelectItemStatus> it2 = this.statusTree.getSubSelectItemList().iterator();
            while (it2.hasNext()) {
                if (CollectionsKt___CollectionsKt.contains(list, it2.next().getDataId())) {
                    try {
                        it2.remove();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mo.com5.sel2.sel6", "u", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
            List<RenderLine> list2 = this.renderInfo;
            if (list2 != null) {
                Intrinsics.checkNotNull(list2);
                int size = list2.size();
                for (int i = 0; i < size; i++) {
                    List<RenderLine> list3 = this.renderInfo;
                    Intrinsics.checkNotNull(list3);
                    RenderLine renderLine = list3.get(i);
                    if (renderLine.getRenderItemList() != null) {
                        List<RenderItem> renderItemList2 = renderLine.getRenderItemList();
                        Intrinsics.checkNotNull(renderItemList2);
                        int size2 = renderItemList2.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            List<RenderItem> renderItemList3 = renderLine.getRenderItemList();
                            Intrinsics.checkNotNull(renderItemList3);
                            RenderItem renderItem2 = renderItemList3.get(i2);
                            if (CollectionsKt___CollectionsKt.contains(list, renderItem2.getDataId())) {
                                renderItem2.setCurrentStatus(null);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void LJIL(String str, SelectItemStatus selectItemStatus, boolean z) {
        Object next;
        BusinessItem businessItem;
        Set<RenderItem> renderItemList;
        if (str != null && str.length() != 0) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"#"}, false, 0, 6, (Object) null);
            if (listSplit$default.isEmpty() || !LJIILLIIL(CollectionsKt___CollectionsKt.toMutableList((Collection) listSplit$default), this.statusTree, selectItemStatus, z)) {
                return;
            }
            Iterator<T> it = this.statusTree.getSubSelectItemList().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((SelectItemStatus) next).getDataId(), listSplit$default.get(0))) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            SelectItemStatus selectItemStatus2 = (SelectItemStatus) next;
            if (selectItemStatus2 != null) {
                LJIJJLI(selectItemStatus2);
                this.mLatestChangedStatus = new Pair<>(selectItemStatus2, Boolean.TRUE);
            }
            for (Map.Entry<String, String> entry : this.itemNeedDelete.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                Map<String, BusinessItem> map = this.businessInfo;
                if (map != null && (businessItem = map.get(key)) != null && (renderItemList = businessItem.getRenderItemList()) != null) {
                    for (RenderItem renderItem : renderItemList) {
                        if (value != null && value.length() != 0) {
                            if (Intrinsics.areEqual(value, renderItem.getStatusPath())) {
                                renderItem.updateStatusOfRenderTree(null);
                            }
                        } else {
                            renderItem.updateStatusOfRenderTree(null);
                        }
                    }
                }
            }
            this.itemNeedDelete.clear();
        }
    }

    public final boolean LJIILLIIL(List<String> dataIdList, SelectListStatus parentSelectList, SelectItemStatus selectItemStatus, boolean z) {
        String componentId;
        Object next;
        Intrinsics.checkNotNullParameter(dataIdList, "dataIdList");
        Intrinsics.checkNotNullParameter(parentSelectList, "parentSelectList");
        if (dataIdList.isEmpty()) {
            return false;
        }
        String str = dataIdList.get(0);
        Iterator<T> it = parentSelectList.getSubSelectItemList().iterator();
        while (true) {
            componentId = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((SelectItemStatus) next).getDataId(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        SelectItemStatus selectItemStatus2 = (SelectItemStatus) next;
        if (selectItemStatus2 == null) {
            if (selectItemStatus == null) {
                return false;
            }
            LJIILJJIL(dataIdList, parentSelectList, selectItemStatus);
            return true;
        }
        CollectionsKt__MutableCollectionsKt.removeFirst(dataIdList);
        if (selectItemStatus == null && dataIdList.isEmpty()) {
            LJIILL(selectItemStatus2);
            return true;
        }
        if (true ^ dataIdList.isEmpty()) {
            if (!(selectItemStatus2 instanceof SelectListStatus)) {
                return false;
            }
            return LJIILLIIL(dataIdList, (SelectListStatus) selectItemStatus2, selectItemStatus, false);
        }
        if (selectItemStatus != null) {
            if (!Intrinsics.areEqual(selectItemStatus.getConditionField(), selectItemStatus2.getConditionField())) {
                parentSelectList.getSubSelectItemList().remove(selectItemStatus2);
                parentSelectList.getSubSelectItemList().add(selectItemStatus);
                selectItemStatus.setParentSelectList(parentSelectList);
            } else if (z) {
                selectItemStatus2.setText(selectItemStatus.getText());
                selectItemStatus2.setType(selectItemStatus.getType());
                selectItemStatus2.setLogText(selectItemStatus.getLogText());
                selectItemStatus2.setConditionField(selectItemStatus.getConditionField());
                selectItemStatus2.setConditionValue(selectItemStatus.getConditionValue());
                selectItemStatus2.setExtraData(selectItemStatus.getExtraData());
                selectItemStatus2.setExtraInfo(selectItemStatus.getExtraInfo());
                selectItemStatus2.setLogInfo(selectItemStatus.getLogInfo());
                selectItemStatus2.setMutex(selectItemStatus.getMutex());
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("该节点已经处于选中态，选中失败 extra_info 相同 ");
        if (selectItemStatus != null) {
            componentId = selectItemStatus.getComponentId();
        }
        sb.append(componentId);
        StringBuilderCache.release(sb);
        return false;
    }
}
