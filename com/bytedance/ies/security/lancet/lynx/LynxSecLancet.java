package com.bytedance.ies.security.lancet.lynx;

import X.C0WNA;
import com.bytedance.ies.security.processor.DouyinProvider;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateData;
import java.util.Map;
import kotlin.Pair;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes26.dex */
public class LynxSecLancet {
    public void renderTemplateUrl(String str, String str2) {
        if (C0WNA.LIZ().LIZLLL()) {
            Origin.callVoid();
            return;
        }
        Pair pairLIZ = DouyinProvider.LIZIZ().LIZ().LIZ((LynxView) This.get(), str);
        if (((Boolean) pairLIZ.getSecond()).booleanValue()) {
            pairLIZ.getFirst();
            Origin.callVoid();
        }
    }

    public void renderTemplateUrl(String str, Map<String, Object> map) {
        if (C0WNA.LIZ().LIZLLL()) {
            Origin.callVoid();
            return;
        }
        Pair pairLIZ = DouyinProvider.LIZIZ().LIZ().LIZ((LynxView) This.get(), str);
        if (((Boolean) pairLIZ.getSecond()).booleanValue()) {
            pairLIZ.getFirst();
            Origin.callVoid();
        }
    }

    public void renderTemplateWithBaseUrl(byte[] bArr, Map<String, Object> map, String str) {
        if (C0WNA.LIZ().LIZLLL()) {
            Origin.callVoid();
            return;
        }
        Pair pairLIZ = DouyinProvider.LIZIZ().LIZ().LIZ((LynxView) This.get(), str);
        if (((Boolean) pairLIZ.getSecond()).booleanValue()) {
            pairLIZ.getFirst();
            Origin.callVoid();
        }
    }

    public void renderTemplateWithBaseUrl(byte[] bArr, String str, String str2) {
        if (C0WNA.LIZ().LIZLLL()) {
            Origin.callVoid();
            return;
        }
        Pair pairLIZ = DouyinProvider.LIZIZ().LIZ().LIZ((LynxView) This.get(), str2);
        if (((Boolean) pairLIZ.getSecond()).booleanValue()) {
            pairLIZ.getFirst();
            Origin.callVoid();
        }
    }

    public void renderTemplateWithBaseUrl(byte[] bArr, TemplateData templateData, String str) {
        if (C0WNA.LIZ().LIZLLL()) {
            Origin.callVoid();
            return;
        }
        Pair pairLIZ = DouyinProvider.LIZIZ().LIZ().LIZ((LynxView) This.get(), str);
        if (((Boolean) pairLIZ.getSecond()).booleanValue()) {
            pairLIZ.getFirst();
            Origin.callVoid();
        }
    }
}
