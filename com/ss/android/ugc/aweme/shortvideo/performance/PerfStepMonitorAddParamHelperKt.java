package com.ss.android.ugc.aweme.shortvideo.performance;

import X.C0QRD;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.vesdk.EventTrace;
import com.ss.android.vesdk.EventTraceType;
import com.ss.ugc.aweme.creation.BizData;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PerfStepMonitorAddParamHelperKt {
    public static final void LIZJ(final EventMapBuilder eventMapBuilder, HashMap<String, EventTrace> map) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        LJ(map, new Function2<String, Object, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitorAddParamHelperKt$addRecorderParam$2
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, Object value) {
                String key = str;
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                eventMapBuilder.appendParam(key, value);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LIZLLL(IPerfStepMonitor.IBuilder iBuilder, HashMap<String, EventTrace> map) {
        Intrinsics.checkNotNullParameter(iBuilder, "<this>");
        LJ(map, new ALambdaS953S0100000_16(iBuilder, 32));
    }

    public static final void LJFF(EventMapBuilder eventMapBuilder, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (shortVideoContext == null) {
            return;
        }
        EditReportModel editReportModel = shortVideoContext.getEditReportModel();
        String str = shortVideoContext.F;
        if (str == null) {
            str = "";
        }
        eventMapBuilder.appendParam("creation_id", str);
        LJI(eventMapBuilder, editReportModel);
    }

    public static final void LIZ(IPerfStepMonitor.IBuilder iBuilder, Creation creation) {
        String shootWay;
        String contentSource;
        String contentType;
        String enterFrom;
        String creationId;
        String enterMethod;
        Intrinsics.checkNotNullParameter(iBuilder, "<this>");
        if (creation == null) {
            return;
        }
        BizData bizData = creation.getBizData();
        String str = "";
        if (bizData == null || (shootWay = bizData.getShootWay()) == null) {
            shootWay = "";
        }
        iBuilder.param("shoot_way", shootWay);
        BizData bizData2 = creation.getBizData();
        if (bizData2 == null || (contentSource = bizData2.getContentSource()) == null) {
            contentSource = "";
        }
        iBuilder.param("content_source", contentSource);
        BizData bizData3 = creation.getBizData();
        if (bizData3 == null || (contentType = bizData3.getContentType()) == null) {
            contentType = "";
        }
        iBuilder.param("content_type", contentType);
        BizData bizData4 = creation.getBizData();
        if (bizData4 == null || (enterFrom = bizData4.getEnterFrom()) == null) {
            enterFrom = "";
        }
        iBuilder.param("enter_from", enterFrom);
        BizData bizData5 = creation.getBizData();
        if (bizData5 == null || (creationId = bizData5.getCreationId()) == null) {
            creationId = "";
        }
        iBuilder.param("creation_id", creationId);
        BizData bizData6 = creation.getBizData();
        if (bizData6 != null && (enterMethod = bizData6.getEnterMethod()) != null) {
            str = enterMethod;
        }
        iBuilder.param("enter_method", str);
    }

    public static final void LIZIZ(IPerfStepMonitor.IBuilder iBuilder, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(iBuilder, "<this>");
        if (shortVideoContext == null) {
            return;
        }
        EditReportModel editReportModel = shortVideoContext.getEditReportModel();
        String shootWay = editReportModel.getShootWay();
        String str = "";
        if (shootWay == null) {
            shootWay = "";
        }
        iBuilder.param("shoot_way", shootWay);
        String contentSource = editReportModel.getContentSource();
        if (contentSource == null) {
            contentSource = "";
        }
        iBuilder.param("content_source", contentSource);
        String contentType = editReportModel.getContentType();
        if (contentType == null) {
            contentType = "";
        }
        iBuilder.param("content_type", contentType);
        String enterFrom = editReportModel.getEnterFrom();
        if (enterFrom == null) {
            enterFrom = "";
        }
        iBuilder.param("enter_from", enterFrom);
        String str2 = shortVideoContext.F;
        if (str2 == null) {
            str2 = "";
        }
        iBuilder.param("creation_id", str2);
        String enterMethod = editReportModel.getEnterMethod();
        if (enterMethod != null) {
            str = enterMethod;
        }
        iBuilder.param("enter_method", str);
    }

    public static final void LJ(HashMap<String, EventTrace> map, Function2<? super String, Object, Unit> function2) {
        EventTraceType eventTraceType;
        if (map == null) {
            return;
        }
        for (Map.Entry<String, EventTrace> entry : map.entrySet()) {
            EventTrace value = entry.getValue();
            String key = entry.getKey();
            if (key != null && value != null && (eventTraceType = value.type) != null) {
                int i = C0QRD.LIZ[eventTraceType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i == 5) {
                                    String customString = value.customString;
                                    Intrinsics.checkNotNullExpressionValue(customString, "customString");
                                    function2.invoke(key, customString);
                                }
                            } else {
                                function2.invoke(key, Double.valueOf(value.customDouble));
                            }
                        } else {
                            function2.invoke(key, Long.valueOf(value.customInt));
                        }
                    } else {
                        function2.invoke(key, Long.valueOf(value.timeStamp));
                    }
                } else {
                    function2.invoke(key, Double.valueOf(value.duration));
                }
            }
        }
    }

    public static final void LJI(EventMapBuilder eventMapBuilder, EditReportModel editReportModel) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (editReportModel == null) {
            return;
        }
        String shootWay = editReportModel.getShootWay();
        String str = "";
        if (shootWay == null) {
            shootWay = "";
        }
        eventMapBuilder.appendParam("shoot_way", shootWay);
        String contentSource = editReportModel.getContentSource();
        if (contentSource == null) {
            contentSource = "";
        }
        eventMapBuilder.appendParam("content_source", contentSource);
        String contentType = editReportModel.getContentType();
        if (contentType == null) {
            contentType = "";
        }
        eventMapBuilder.appendParam("content_type", contentType);
        String enterFrom = editReportModel.getEnterFrom();
        if (enterFrom == null) {
            enterFrom = "";
        }
        eventMapBuilder.appendParam("enter_from", enterFrom);
        String enterMethod = editReportModel.getEnterMethod();
        if (enterMethod != null) {
            str = enterMethod;
        }
        eventMapBuilder.appendParam("enter_method", str);
    }
}
