package com.ss.android.socialbase.downloader.segment;

/* loaded from: classes35.dex */
public class OutputStub implements IOutput {
    public final IOutput output;
    public final IOutput target;

    @Override // com.ss.android.socialbase.downloader.segment.IOutput
    public void write(Buffer buffer) {
        buffer.output = this.target;
        this.output.write(buffer);
    }

    public OutputStub(IOutput iOutput, IOutput iOutput2) {
        this.output = iOutput;
        this.target = iOutput2;
    }
}
