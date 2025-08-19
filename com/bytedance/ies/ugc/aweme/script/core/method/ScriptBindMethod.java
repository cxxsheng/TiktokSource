package com.bytedance.ies.ugc.aweme.script.core.method;

/* loaded from: classes32.dex */
public class ScriptBindMethod extends TargetMethod {
    public IScriptMethod method;

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IMethod
    public Object invoke(Object obj) {
        return this.method.targetInvoke(this.target, obj);
    }

    public ScriptBindMethod(Object obj, IScriptMethod iScriptMethod) {
        super(iScriptMethod.name(), obj);
        this.method = iScriptMethod;
    }
}
