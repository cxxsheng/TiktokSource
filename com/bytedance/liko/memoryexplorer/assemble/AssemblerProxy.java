package com.bytedance.liko.memoryexplorer.assemble;

/* loaded from: classes49.dex */
public abstract class AssemblerProxy<T> implements IAssembler<T> {
    public final IAssembler mHtmlAssembler;

    public void writeDivider() {
        writeLine("<DIV style=\"BORDER-TOP: #999999 1px dashed; OVERFLOW: hidden; HEIGHT: 1px\"></DIV>");
    }

    public AssemblerProxy(IAssembler iAssembler) {
        this.mHtmlAssembler = iAssembler;
    }

    public void writeLine(String str) {
        IAssembler iAssembler = this.mHtmlAssembler;
        if (iAssembler != null) {
            iAssembler.onAssemble(str);
        }
    }

    public void nothingFound(String str) {
        writeLine(String.format("<div><h2  class=\"success\" align=\"center\">%s</h2></div>", str));
    }
}
