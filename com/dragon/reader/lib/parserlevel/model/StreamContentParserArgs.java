package com.dragon.reader.lib.parserlevel.model;

import com.dragon.reader.lib.parserlevel.StreamParseCallback;

/* loaded from: classes43.dex */
public final class StreamContentParserArgs {
    public final ContentParserArgs args;
    public final StreamParseCallback parseCallback;

    public final ContentParserArgs getArgs() {
        return this.args;
    }

    public final StreamParseCallback getParseCallback() {
        return this.parseCallback;
    }

    public StreamContentParserArgs(ContentParserArgs contentParserArgs, StreamParseCallback streamParseCallback) {
        this.args = contentParserArgs;
        this.parseCallback = streamParseCallback;
    }
}
